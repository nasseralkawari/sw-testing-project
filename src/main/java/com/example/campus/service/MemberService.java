package com.example.campus.service;

import com.example.campus.domain.AccountStatus;
import com.example.campus.domain.Member;
import com.example.campus.domain.AppSettings;
import com.example.campus.repository.LoanRepository;
import com.example.campus.repository.MemberRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class MemberService {
    private final MemberRepository memberRepository;
    private final LoanRepository loanRepository;
    private final SettingsService settingsService;

    public MemberService(MemberRepository memberRepository, LoanRepository loanRepository, SettingsService settingsService) {
        this.memberRepository = memberRepository;
        this.loanRepository = loanRepository;
        this.settingsService = settingsService;
    }

    public List<Member> findAll() {
        return memberRepository.findAll();
    }

    public Optional<Member> findById(Long id) {
        return memberRepository.findById(id);
    }

    public Member save(Member member) {
        updateAccountStatus(member);
        return memberRepository.save(member);
    }

    public void deleteById(Long id) {
        memberRepository.deleteById(id);
    }

    public void updateAccountStatus(Member member) {
        AppSettings settings = settingsService.getSettings();
        LocalDate today = LocalDate.now();

        // Check if fines exceed threshold
        if (member.getTotalOutstandingFines().compareTo(settings.getFineThresholdForBlocking()) > 0) {
            member.setAccountStatus(AccountStatus.BLOCKED);
            return;
        }

        long overdueCount = loanRepository.findOverdue(today).stream()
                .filter(loan -> loan.getMember().getId().equals(member.getId()))
                .count();
        if (overdueCount > 3) {
            member.setAccountStatus(AccountStatus.BLOCKED);
            return;
        }

        member.setAccountStatus(AccountStatus.ACTIVE);
    }

    public boolean isBlocked(Member member) {
        return member.getAccountStatus() == AccountStatus.BLOCKED;
    }
}

