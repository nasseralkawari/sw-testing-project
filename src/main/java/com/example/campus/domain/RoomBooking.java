package com.example.campus.domain;

import java.time.LocalDate;
import java.time.LocalTime;

public class RoomBooking {
    private Long id;
    private Room room;
    private Member member;
    private LocalDate date;
    private LocalTime startTime;
    private LocalTime endTime;
    private RoomBookingStatus status;

    public RoomBooking() {
        this.status = RoomBookingStatus.CONFIRMED;
    }

    public RoomBooking(Long id, Room room, Member member, LocalDate date, LocalTime startTime, LocalTime endTime, RoomBookingStatus status) {
        this.id = id;
        this.room = room;
        this.member = member;
        this.date = date;
        this.startTime = startTime;
        this.endTime = endTime;
        this.status = status != null ? status : RoomBookingStatus.CONFIRMED;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Room getRoom() {
        return room;
    }

    public void setRoom(Room room) {
        this.room = room;
    }

    public Member getMember() {
        return member;
    }

    public void setMember(Member member) {
        this.member = member;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalTime startTime) {
        this.startTime = startTime;
    }

    public LocalTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalTime endTime) {
        this.endTime = endTime;
    }

    public RoomBookingStatus getStatus() {
        return status;
    }

    public void setStatus(RoomBookingStatus status) {
        this.status = status;
    }
}

