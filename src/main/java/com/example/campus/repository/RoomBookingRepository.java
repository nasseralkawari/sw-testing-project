package com.example.campus.repository;

import com.example.campus.domain.Member;
import com.example.campus.domain.Room;
import com.example.campus.domain.RoomBooking;
import com.example.campus.domain.RoomBookingStatus;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Repository
public class RoomBookingRepository {
    private final Map<Long, RoomBooking> bookings = new HashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public List<RoomBooking> findAll() {
        return new ArrayList<>(bookings.values());
    }

    public Optional<RoomBooking> findById(Long id) {
        return Optional.ofNullable(bookings.get(id));
    }

    public RoomBooking save(RoomBooking booking) {
        if (booking.getId() == null) {
            booking.setId(idGenerator.getAndIncrement());
        }
        bookings.put(booking.getId(), booking);
        return booking;
    }

    public void deleteById(Long id) {
        bookings.remove(id);
    }

    public List<RoomBooking> findByRoomAndDate(Room room, LocalDate date) {
        return bookings.values().stream()
                .filter(booking -> booking.getRoom().getId().equals(room.getId()))
                .filter(booking -> booking.getDate().equals(date))
                .filter(booking -> booking.getStatus() == RoomBookingStatus.CONFIRMED)
                .collect(Collectors.toList());
    }

    public List<RoomBooking> findByMemberAndDate(Member member, LocalDate date) {
        return bookings.values().stream()
                .filter(booking -> booking.getMember().getId().equals(member.getId()))
                .filter(booking -> booking.getDate().equals(date))
                .filter(booking -> booking.getStatus() == RoomBookingStatus.CONFIRMED)
                .collect(Collectors.toList());
    }
}

