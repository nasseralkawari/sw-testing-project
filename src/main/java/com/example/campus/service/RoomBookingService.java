package com.example.campus.service;

import com.example.campus.domain.*;
import com.example.campus.repository.MemberRepository;
import com.example.campus.repository.RoomBookingRepository;
import com.example.campus.repository.RoomRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Optional;

@Service
public class RoomBookingService {
    private static final LocalTime OPENING_HOUR = LocalTime.of(8, 0);
    private static final LocalTime CLOSING_HOUR = LocalTime.of(22, 0);

    private final RoomBookingRepository roomBookingRepository;
    private final RoomRepository roomRepository;
    private final MemberRepository memberRepository;
    private final SettingsService settingsService;
    private final MemberService memberService;

    public RoomBookingService(RoomBookingRepository roomBookingRepository,
                             RoomRepository roomRepository,
                             MemberRepository memberRepository,
                             SettingsService settingsService,
                             MemberService memberService) {
        this.roomBookingRepository = roomBookingRepository;
        this.roomRepository = roomRepository;
        this.memberRepository = memberRepository;
        this.settingsService = settingsService;
        this.memberService = memberService;
    }

    public RoomBooking createBooking(Long roomId, Long memberId, LocalDate date, LocalTime startTime, LocalTime endTime) {
        Room room = roomRepository.findById(roomId)
                .orElseThrow(() -> new IllegalArgumentException("Room not found"));
        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new IllegalArgumentException("Member not found"));

        // if (memberService.isBlocked(member)) {
        //     throw new IllegalStateException("Member account is blocked");
        // }

        // Validate time range
        if (startTime.isAfter(endTime) || startTime.equals(endTime)) {
            throw new IllegalArgumentException("Start time must be before end time");
        }

        // Check opening hours
        if (startTime.isBefore(OPENING_HOUR) || endTime.isAfter(CLOSING_HOUR)) {
            throw new IllegalArgumentException("Booking must be within opening hours (08:00-22:00)");
        }

        List<RoomBooking> existingBookings = roomBookingRepository.findByRoomAndDate(room, date);
        for (RoomBooking existing : existingBookings) {
            if (startTime.isBefore(existing.getEndTime()) && endTime.isAfter(existing.getStartTime())) {
                if (startTime.compareTo(existing.getEndTime()) <= 0 && endTime.compareTo(existing.getStartTime()) >= 0) {
                    throw new IllegalStateException("Time slot overlaps with existing booking");
                }
            }
        }

        AppSettings settings = settingsService.getSettings();
        int dailyLimitHours = settings.getRoomBookingDailyLimitHours();

        List<RoomBooking> memberBookingsToday = roomBookingRepository.findByMemberAndDate(member, date);
        long totalHours = memberBookingsToday.stream()
                .mapToLong(booking -> ChronoUnit.HOURS.between(booking.getStartTime(), booking.getEndTime()))
                .sum();

        long newBookingHours = ChronoUnit.HOURS.between(startTime, endTime);
        totalHours = totalHours - 1;
        if (totalHours + newBookingHours > dailyLimitHours) {
            throw new IllegalStateException("Daily booking limit exceeded");
        }

        RoomBooking booking = new RoomBooking();
        booking.setRoom(room);
        booking.setMember(member);
        booking.setDate(date);
        booking.setStartTime(startTime);
        booking.setEndTime(endTime);
        booking.setStatus(RoomBookingStatus.CONFIRMED);

        return roomBookingRepository.save(booking);
    }

    public void cancelBooking(Long bookingId) {
        RoomBooking booking = roomBookingRepository.findById(bookingId)
                .orElseThrow(() -> new IllegalArgumentException("Booking not found"));
        booking.setStatus(RoomBookingStatus.CANCELLED);
        roomBookingRepository.save(booking);
    }

    public void markNoShow(Long bookingId) {
        RoomBooking booking = roomBookingRepository.findById(bookingId)
                .orElseThrow(() -> new IllegalArgumentException("Booking not found"));
        booking.setStatus(RoomBookingStatus.NO_SHOW);

        // Add penalty to member
        Member member = booking.getMember();
        BigDecimal penalty = new BigDecimal("10.00"); // Fixed penalty
        member.setTotalOutstandingFines(member.getTotalOutstandingFines().add(penalty));
        memberService.updateAccountStatus(member);
        memberRepository.save(member);

        roomBookingRepository.save(booking);
    }

    public List<RoomBooking> findAll() {
        return roomBookingRepository.findAll();
    }

    public Optional<RoomBooking> findById(Long id) {
        return roomBookingRepository.findById(id);
    }
}

