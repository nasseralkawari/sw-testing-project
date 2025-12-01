package com.example.campus.controller;

import com.example.campus.domain.AccountStatus;
import com.example.campus.service.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.time.LocalDate;

@Controller
public class DashboardController {
    private final BookService bookService;
    private final MemberService memberService;
    private final LoanService loanService;
    private final ReservationService reservationService;
    private final RoomService roomService;
    private final RoomBookingService roomBookingService;

    public DashboardController(BookService bookService, MemberService memberService,
                              LoanService loanService, ReservationService reservationService,
                              RoomService roomService, RoomBookingService roomBookingService) {
        this.bookService = bookService;
        this.memberService = memberService;
        this.loanService = loanService;
        this.reservationService = reservationService;
        this.roomService = roomService;
        this.roomBookingService = roomBookingService;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("totalBooks", bookService.findAll().size());
        model.addAttribute("totalMembers", memberService.findAll().size());
        model.addAttribute("activeLoans", loanService.findActiveLoans().size());
        model.addAttribute("overdueLoans", loanService.findOverdueLoans(LocalDate.now()).size());
        model.addAttribute("totalReservations", reservationService.findAll().size());
        model.addAttribute("totalRooms", roomService.findAll().size());
        model.addAttribute("totalBookings", roomBookingService.findAll().size());
        model.addAttribute("blockedMembers", memberService.findAll().stream()
                .filter(m -> m.getAccountStatus() == AccountStatus.BLOCKED)
                .count());
        return "dashboard/index";
    }
}

