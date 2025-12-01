package com.example.campus.controller;

import com.example.campus.service.MemberService;
import com.example.campus.service.RoomBookingService;
import com.example.campus.service.RoomService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.time.LocalTime;

@Controller
@RequestMapping("/roombookings")
public class RoomBookingController {
    private final RoomBookingService roomBookingService;
    private final RoomService roomService;
    private final MemberService memberService;

    public RoomBookingController(RoomBookingService roomBookingService, RoomService roomService, MemberService memberService) {
        this.roomBookingService = roomBookingService;
        this.roomService = roomService;
        this.memberService = memberService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("bookings", roomBookingService.findAll());
        return "roombookings/list";
    }

    @GetMapping("/new")
    public String newBookingForm(Model model) {
        model.addAttribute("rooms", roomService.findAll());
        model.addAttribute("members", memberService.findAll());
        return "roombookings/form";
    }

    @PostMapping
    public String create(@RequestParam Long roomId, @RequestParam Long memberId,
                        @RequestParam LocalDate date, @RequestParam LocalTime startTime,
                        @RequestParam LocalTime endTime, RedirectAttributes redirectAttributes) {
        try {
            roomBookingService.createBooking(roomId, memberId, date, startTime, endTime);
            redirectAttributes.addFlashAttribute("message", "Room booking created successfully");
        } catch (IllegalStateException | IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/roombookings";
    }

    @PostMapping("/{id}/cancel")
    public String cancel(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            roomBookingService.cancelBooking(id);
            redirectAttributes.addFlashAttribute("message", "Booking cancelled successfully");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("error", "Booking not found");
        }
        return "redirect:/roombookings";
    }

    @PostMapping("/{id}/noshow")
    public String markNoShow(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            roomBookingService.markNoShow(id);
            redirectAttributes.addFlashAttribute("message", "Booking marked as no-show");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("error", "Booking not found");
        }
        return "redirect:/roombookings";
    }
}

