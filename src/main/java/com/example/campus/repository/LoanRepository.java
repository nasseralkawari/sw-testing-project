package com.example.campus.repository;

import com.example.campus.domain.Loan;
import com.example.campus.domain.Member;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Repository
public class LoanRepository {
    private final Map<Long, Loan> loans = new HashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public List<Loan> findAll() {
        return new ArrayList<>(loans.values());
    }

    public Optional<Loan> findById(Long id) {
        return Optional.ofNullable(loans.get(id));
    }

    public Loan save(Loan loan) {
        if (loan.getId() == null) {
            loan.setId(idGenerator.getAndIncrement());
        }
        loans.put(loan.getId(), loan);
        return loan;
    }

    public void deleteById(Long id) {
        loans.remove(id);
    }

    public List<Loan> findByMember(Member member) {
        return loans.values().stream()
                .filter(loan -> loan.getMember().getId().equals(member.getId()))
                .collect(Collectors.toList());
    }

    public List<Loan> findActiveByMember(Member member) {
        return loans.values().stream()
                .filter(loan -> loan.getMember().getId().equals(member.getId()))
                .filter(Loan::isActive)
                .collect(Collectors.toList());
    }

    public List<Loan> findOverdue(LocalDate today) {
        return loans.values().stream()
                .filter(loan -> loan.getReturnDate() == null && loan.getDueDate().isBefore(today))
                .collect(Collectors.toList());
    }
}

