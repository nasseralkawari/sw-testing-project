package com.example.campus.controller;

import com.example.campus.domain.Reservation;
import com.example.campus.service.BookService;
import com.example.campus.service.MemberService;
import com.example.campus.service.ReservationService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/reservations")
public class ReservationController {
    private final ReservationService reservationService;
    private final BookService bookService;
    private final MemberService memberService;

    public ReservationController(ReservationService reservationService, BookService bookService, MemberService memberService) {
        this.reservationService = reservationService;
        this.bookService = bookService;
        this.memberService = memberService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("reservations", reservationService.findAll());
        return "reservations/list";
    }

    @GetMapping("/new")
    public String newReservationForm(Model model) {
        model.addAttribute("reservation", new Reservation());
        model.addAttribute("books", bookService.findAll());
        model.addAttribute("members", memberService.findAll());
        return "reservations/form";
    }

    @PostMapping
    public String create(@RequestParam Long bookId, @RequestParam Long memberId, RedirectAttributes redirectAttributes) {
        try {
            reservationService.createReservation(bookId, memberId);
            redirectAttributes.addFlashAttribute("message", "Reservation created successfully");
        } catch (IllegalStateException | IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/reservations";
    }

    @PostMapping("/{id}/cancel")
    public String cancel(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            reservationService.cancelReservation(id);
            redirectAttributes.addFlashAttribute("message", "Reservation cancelled successfully");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("error", "Reservation not found");
        }
        return "redirect:/reservations";
    }
}

