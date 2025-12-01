package com.example.campus.config;

import com.example.campus.domain.*;
import com.example.campus.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

@Component
public class DataSeeder implements CommandLineRunner {
    private final BookRepository bookRepository;
    private final MemberRepository memberRepository;
    private final LoanRepository loanRepository;
    private final ReservationRepository reservationRepository;
    private final RoomRepository roomRepository;
    private final RoomBookingRepository roomBookingRepository;

    public DataSeeder(BookRepository bookRepository, MemberRepository memberRepository,
                     LoanRepository loanRepository, ReservationRepository reservationRepository,
                     RoomRepository roomRepository, RoomBookingRepository roomBookingRepository) {
        this.bookRepository = bookRepository;
        this.memberRepository = memberRepository;
        this.loanRepository = loanRepository;
        this.reservationRepository = reservationRepository;
        this.roomRepository = roomRepository;
        this.roomBookingRepository = roomBookingRepository;
    }

    @Override
    public void run(String... args) {
        seedBooks();
        seedMembers();
        seedLoans();
        seedReservations();
        seedRooms();
        seedRoomBookings();
    }

    private void seedBooks() {
        bookRepository.save(new Book(null, "Introduction to Java", "John Smith", 2020, "Programming", 5, 3));
        bookRepository.save(new Book(null, "Spring Boot in Action", "Jane Doe", 2021, "Programming", 3, 0));
        bookRepository.save(new Book(null, "Software Testing Fundamentals", "Alice Johnson", 2019, "Testing", 4, 2));
        bookRepository.save(new Book(null, "Database Design", "Bob Williams", 2022, "Database", 6, 4));
        bookRepository.save(new Book(null, "Web Development", "Charlie Brown", 2023, "Web", 2, 1));
    }

    private void seedMembers() {
        memberRepository.save(new Member(null, "Alice Student", "alice@university.edu", MembershipType.STUDENT, BigDecimal.ZERO, AccountStatus.ACTIVE));
        memberRepository.save(new Member(null, "Bob Staff", "bob@university.edu", MembershipType.STAFF, new BigDecimal("25.50"), AccountStatus.ACTIVE));
        memberRepository.save(new Member(null, "Charlie External", "charlie@external.com", MembershipType.EXTERNAL, new BigDecimal("60.00"), AccountStatus.BLOCKED));
        memberRepository.save(new Member(null, "Diana Student", "diana@university.edu", MembershipType.STUDENT, BigDecimal.ZERO, AccountStatus.ACTIVE));
        memberRepository.save(new Member(null, "Eve Staff", "eve@university.edu", MembershipType.STAFF, new BigDecimal("10.00"), AccountStatus.ACTIVE));
    }

    private void seedLoans() {
        Book book1 = bookRepository.findAll().get(0);
        Book book2 = bookRepository.findAll().get(1);
        Member member1 = memberRepository.findAll().get(0);
        Member member2 = memberRepository.findAll().get(1);
        Member member3 = memberRepository.findAll().get(2);

        // Active loan
        Loan loan1 = new Loan();
        loan1.setBook(book1);
        loan1.setMember(member1);
        loan1.setLoanDate(LocalDate.now().minusDays(5));
        loan1.setDueDate(LocalDate.now().plusDays(9));
        loanRepository.save(loan1);

        // Overdue loan
        Loan loan2 = new Loan();
        loan2.setBook(book2);
        loan2.setMember(member2);
        loan2.setLoanDate(LocalDate.now().minusDays(20));
        loan2.setDueDate(LocalDate.now().minusDays(5)); // Overdue by 5 days
        loanRepository.save(loan2);

        // Another overdue loan
        Loan loan3 = new Loan();
        loan3.setBook(book1);
        loan3.setMember(member3);
        loan3.setLoanDate(LocalDate.now().minusDays(15));
        loan3.setDueDate(LocalDate.now().minusDays(2)); // Overdue by 2 days
        loanRepository.save(loan3);

        // Returned loan
        Loan loan4 = new Loan();
        loan4.setBook(bookRepository.findAll().get(2));
        loan4.setMember(member1);
        loan4.setLoanDate(LocalDate.now().minusDays(20));
        loan4.setDueDate(LocalDate.now().minusDays(6));
        loan4.setReturnDate(LocalDate.now().minusDays(3));
        loan4.setLateFee(new BigDecimal("3.00"));
        loanRepository.save(loan4);
    }

    private void seedReservations() {
        Book book2 = bookRepository.findAll().get(1); // Book with 0 available copies
        Member member1 = memberRepository.findAll().get(0);
        Member member4 = memberRepository.findAll().get(3);

        Reservation res1 = new Reservation();
        res1.setBook(book2);
        res1.setMember(member1);
        res1.setCreatedAt(LocalDate.now().minusDays(3));
        res1.setStatus(ReservationStatus.ACTIVE);
        reservationRepository.save(res1);

        Reservation res2 = new Reservation();
        res2.setBook(book2);
        res2.setMember(member4);
        res2.setCreatedAt(LocalDate.now().minusDays(1));
        res2.setStatus(ReservationStatus.ACTIVE);
        reservationRepository.save(res2);
    }

    private void seedRooms() {
        roomRepository.save(new Room(null, "Study Room A", 4, true, true));
        roomRepository.save(new Room(null, "Study Room B", 6, false, true));
        roomRepository.save(new Room(null, "Study Room C", 8, true, false));
        roomRepository.save(new Room(null, "Quiet Study Room", 2, false, false));
    }

    private void seedRoomBookings() {
        Room room1 = roomRepository.findAll().get(0);
        Room room2 = roomRepository.findAll().get(1);
        Member member1 = memberRepository.findAll().get(0);
        Member member2 = memberRepository.findAll().get(1);

        // Booking today
        RoomBooking booking1 = new RoomBooking();
        booking1.setRoom(room1);
        booking1.setMember(member1);
        booking1.setDate(LocalDate.now());
        booking1.setStartTime(LocalTime.of(10, 0));
        booking1.setEndTime(LocalTime.of(12, 0));
        booking1.setStatus(RoomBookingStatus.CONFIRMED);
        roomBookingRepository.save(booking1);

        // Booking tomorrow
        RoomBooking booking2 = new RoomBooking();
        booking2.setRoom(room2);
        booking2.setMember(member2);
        booking2.setDate(LocalDate.now().plusDays(1));
        booking2.setStartTime(LocalTime.of(14, 0));
        booking2.setEndTime(LocalTime.of(16, 0));
        booking2.setStatus(RoomBookingStatus.CONFIRMED);
        roomBookingRepository.save(booking2);

        // Booking near opening hours (edge case)
        RoomBooking booking3 = new RoomBooking();
        booking3.setRoom(room1);
        booking3.setMember(member1);
        booking3.setDate(LocalDate.now().plusDays(2));
        booking3.setStartTime(LocalTime.of(8, 0));
        booking3.setEndTime(LocalTime.of(10, 0));
        booking3.setStatus(RoomBookingStatus.CONFIRMED);
        roomBookingRepository.save(booking3);

        // Booking near closing hours (edge case)
        RoomBooking booking4 = new RoomBooking();
        booking4.setRoom(room2);
        booking4.setMember(member2);
        booking4.setDate(LocalDate.now().plusDays(2));
        booking4.setStartTime(LocalTime.of(20, 0));
        booking4.setEndTime(LocalTime.of(22, 0));
        booking4.setStatus(RoomBookingStatus.CONFIRMED);
        roomBookingRepository.save(booking4);

        // No-show booking
        RoomBooking booking5 = new RoomBooking();
        booking5.setRoom(room1);
        booking5.setMember(member1);
        booking5.setDate(LocalDate.now().minusDays(1));
        booking5.setStartTime(LocalTime.of(9, 0));
        booking5.setEndTime(LocalTime.of(11, 0));
        booking5.setStatus(RoomBookingStatus.NO_SHOW);
        roomBookingRepository.save(booking5);
    }
}

