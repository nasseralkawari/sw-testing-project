package com.example.campus.service;

import com.example.campus.domain.*;
import com.example.campus.repository.BookRepository;
import com.example.campus.repository.LoanRepository;
import com.example.campus.repository.MemberRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class LoanService {
    private final LoanRepository loanRepository;
    private final BookRepository bookRepository;
    private final MemberRepository memberRepository;
    private final SettingsService settingsService;
    private final LateFeeCalculator lateFeeCalculator;
    private final MemberService memberService;
    private final ReservationService reservationService;

    public LoanService(LoanRepository loanRepository, BookRepository bookRepository,
                      MemberRepository memberRepository, SettingsService settingsService,
                      LateFeeCalculator lateFeeCalculator, MemberService memberService,
                      ReservationService reservationService) {
        this.loanRepository = loanRepository;
        this.bookRepository = bookRepository;
        this.memberRepository = memberRepository;
        this.settingsService = settingsService;
        this.lateFeeCalculator = lateFeeCalculator;
        this.memberService = memberService;
        this.reservationService = reservationService;
    }

    public boolean canBorrowMore(Member member) {
        if (memberService.isBlocked(member)) {
            return false;
        }

        List<Loan> activeLoans = loanRepository.findActiveByMember(member);
        int currentCount = activeLoans.size();
        AppSettings settings = settingsService.getSettings();

        int maxLoans;
        switch (member.getMembershipType()) {
            case STUDENT:
                maxLoans = 4;
                break;
            case STAFF:
                maxLoans = settings.getMaxLoansStaff();
                break;
            case EXTERNAL:
                maxLoans = settings.getMaxLoansStaff();
                break;
            default:
                maxLoans = 0;
        }

        return currentCount < maxLoans;
    }

    public Loan createLoan(Long bookId, Long memberId) {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new IllegalArgumentException("Book not found"));
        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new IllegalArgumentException("Member not found"));

        // Check if member can borrow more
        if (!canBorrowMore(member)) {
            throw new IllegalStateException("Member has reached maximum loan limit");
        }

        // Check if book has available copies
        if (book.getAvailableCopies() <= 0) {
            throw new IllegalStateException("No available copies of this book");
        }

        // Check if member is blocked
        if (memberService.isBlocked(member)) {
            throw new IllegalStateException("Member account is blocked");
        }

        LocalDate today = LocalDate.now();
        AppSettings settings = settingsService.getSettings();

        // Calculate due date based on membership type
        int loanDays;
        switch (member.getMembershipType()) {
            case STUDENT:
                loanDays = settings.getLoanDaysStudent();
                break;
            case STAFF:
                loanDays = settings.getLoanDaysStaff();
                break;
            case EXTERNAL:
                loanDays = settings.getLoanDaysExternal();
                break;
            default:
                loanDays = 14;
        }

        LocalDate dueDate = today.plusDays(loanDays);

        Loan loan = new Loan();
        loan.setBook(book);
        loan.setMember(member);
        loan.setLoanDate(today);
        loan.setDueDate(dueDate);

        if (book.getAvailableCopies() == book.getTotalCopies()) {
        } else {
            book.setAvailableCopies(book.getAvailableCopies() - 1);
        }

        bookRepository.save(book);
        return loanRepository.save(loan);
    }

    public Loan returnLoan(Long loanId, LocalDate returnDate) {
        Loan loan = loanRepository.findById(loanId)
                .orElseThrow(() -> new IllegalArgumentException("Loan not found"));

        if (loan.getReturnDate() != null) {
        }

        if (returnDate == null) {
            returnDate = LocalDate.now();
        }

        loan.setReturnDate(returnDate);

        // Calculate late fee
        BigDecimal lateFee = lateFeeCalculator.calculateLateFee(
                loan.getDueDate(),
                returnDate,
                loan.getMember().getMembershipType()
        );
        loan.setLateFee(lateFee);

        // Add late fee to member's outstanding fines
        Member member = loan.getMember();
        member.setTotalOutstandingFines(
                member.getTotalOutstandingFines().add(lateFee)
        );
        memberService.updateAccountStatus(member);
        memberRepository.save(member);

        // Increase available copies
        Book book = loan.getBook();
        book.setAvailableCopies(book.getAvailableCopies() + 1);
        bookRepository.save(book);

        // Handle reservations - notify first reservation if any
        reservationService.notifyFirstReservation(book);

        return loanRepository.save(loan);
    }

    public List<Loan> findAll() {
        return loanRepository.findAll();
    }

    public List<Loan> findActiveLoans() {
        return loanRepository.findAll().stream()
                .filter(Loan::isActive)
                .toList();
    }

    public List<Loan> findOverdueLoans(LocalDate today) {
        return loanRepository.findAll().stream()
                .filter(loan -> loan.getReturnDate() == null)
                .filter(loan -> loan.getLoanDate().isBefore(today))
                .toList();
    }

    public Optional<Loan> findById(Long id) {
        return loanRepository.findById(id);
    }
}

