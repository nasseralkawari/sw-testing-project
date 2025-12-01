package com.example.campus.domain;

import java.time.LocalDate;

public class Reservation {
    private Long id;
    private Book book;
    private Member member;
    private LocalDate createdAt;
    private ReservationStatus status;

    public Reservation() {
        this.status = ReservationStatus.ACTIVE;
    }

    public Reservation(Long id, Book book, Member member, LocalDate createdAt, ReservationStatus status) {
        this.id = id;
        this.book = book;
        this.member = member;
        this.createdAt = createdAt;
        this.status = status != null ? status : ReservationStatus.ACTIVE;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public Member getMember() {
        return member;
    }

    public void setMember(Member member) {
        this.member = member;
    }

    public LocalDate getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDate createdAt) {
        this.createdAt = createdAt;
    }

    public ReservationStatus getStatus() {
        return status;
    }

    public void setStatus(ReservationStatus status) {
        this.status = status;
    }
}

