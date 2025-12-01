package com.example.campus.controller;

import com.example.campus.domain.Room;
import com.example.campus.service.RoomService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;

@Controller
@RequestMapping("/rooms")
public class RoomController {
    private final RoomService roomService;

    public RoomController(RoomService roomService) {
        this.roomService = roomService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("rooms", roomService.findAll());
        return "rooms/list";
    }

    @GetMapping("/new")
    public String newRoomForm(Model model) {
        model.addAttribute("room", new Room());
        return "rooms/form";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        Optional<Room> room = roomService.findById(id);
        if (room.isPresent()) {
            model.addAttribute("room", room.get());
            return "rooms/form";
        }
        return "redirect:/rooms";
    }

    @PostMapping
    public String save(@ModelAttribute Room room, RedirectAttributes redirectAttributes) {
        roomService.save(room);
        redirectAttributes.addFlashAttribute("message", "Room saved successfully");
        return "redirect:/rooms";
    }
}

