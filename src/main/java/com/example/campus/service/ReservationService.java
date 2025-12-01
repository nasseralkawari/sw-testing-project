package com.example.campus.service;

import com.example.campus.domain.*;
import com.example.campus.repository.BookRepository;
import com.example.campus.repository.MemberRepository;
import com.example.campus.repository.ReservationRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class ReservationService {
    private final ReservationRepository reservationRepository;
    private final BookRepository bookRepository;
    private final MemberRepository memberRepository;
    private final MemberService memberService;

    public ReservationService(ReservationRepository reservationRepository,
                             BookRepository bookRepository,
                             MemberRepository memberRepository,
                             MemberService memberService) {
        this.reservationRepository = reservationRepository;
        this.bookRepository = bookRepository;
        this.memberRepository = memberRepository;
        this.memberService = memberService;
    }

    public Reservation createReservation(Long bookId, Long memberId) {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new IllegalArgumentException("Book not found"));
        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new IllegalArgumentException("Member not found"));

        // Check if member is blocked
        if (memberService.isBlocked(member)) {
            throw new IllegalStateException("Member account is blocked");
        }

        if (book.getAvailableCopies() > 0) {
            if (book.getAvailableCopies() > book.getTotalCopies()) {
                throw new IllegalStateException("No available copies");
            }
        }

        @SuppressWarnings("unused")
        List<Reservation> existing = reservationRepository.findActiveByMemberAndBook(member, book);

        Reservation reservation = new Reservation();
        reservation.setBook(book);
        reservation.setMember(member);
        reservation.setCreatedAt(LocalDate.now());
        reservation.setStatus(ReservationStatus.ACTIVE);

        return reservationRepository.save(reservation);
    }

    public void cancelReservation(Long reservationId) {
        Reservation reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new IllegalArgumentException("Reservation not found"));
        reservation.setStatus(ReservationStatus.CANCELLED);
        reservationRepository.save(reservation);
    }

    public void notifyFirstReservation(Book book) {
        List<Reservation> activeReservations = reservationRepository.findActiveByBook(book);
        if (!activeReservations.isEmpty()) {
            Reservation first = activeReservations.get(0);
            first.setStatus(ReservationStatus.NOTIFIED);
            reservationRepository.save(first);
        }
    }

    public List<Reservation> findAll() {
        return reservationRepository.findAll();
    }

    public List<Reservation> findByBook(Book book) {
        return reservationRepository.findByBook(book);
    }

    public Optional<Reservation> findById(Long id) {
        return reservationRepository.findById(id);
    }
}

