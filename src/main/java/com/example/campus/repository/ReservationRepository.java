package com.example.campus.repository;

import com.example.campus.domain.Book;
import com.example.campus.domain.Member;
import com.example.campus.domain.Reservation;
import com.example.campus.domain.ReservationStatus;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Repository
public class ReservationRepository {
    private final Map<Long, Reservation> reservations = new HashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public List<Reservation> findAll() {
        return new ArrayList<>(reservations.values());
    }

    public Optional<Reservation> findById(Long id) {
        return Optional.ofNullable(reservations.get(id));
    }

    public Reservation save(Reservation reservation) {
        if (reservation.getId() == null) {
            reservation.setId(idGenerator.getAndIncrement());
        }
        reservations.put(reservation.getId(), reservation);
        return reservation;
    }

    public void deleteById(Long id) {
        reservations.remove(id);
    }

    public List<Reservation> findByBook(Book book) {
        return reservations.values().stream()
                .filter(reservation -> reservation.getBook().getId().equals(book.getId()))
                .collect(Collectors.toList());
    }

    public List<Reservation> findActiveByBook(Book book) {
        return reservations.values().stream()
                .filter(reservation -> reservation.getBook().getId().equals(book.getId()))
                .filter(reservation -> reservation.getStatus() == ReservationStatus.ACTIVE)
                .sorted(Comparator.comparing(Reservation::getCreatedAt))
                .collect(Collectors.toList());
    }

    public List<Reservation> findActiveByMemberAndBook(Member member, Book book) {
        return reservations.values().stream()
                .filter(reservation -> reservation.getMember().getId().equals(member.getId()))
                .filter(reservation -> reservation.getBook().getId().equals(book.getId()))
                .filter(reservation -> reservation.getStatus() == ReservationStatus.ACTIVE)
                .collect(Collectors.toList());
    }
}

