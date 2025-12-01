package com.example.campus.controller;

import com.example.campus.domain.AppSettings;
import com.example.campus.service.SettingsService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/settings")
public class SettingsController {
    private final SettingsService settingsService;

    public SettingsController(SettingsService settingsService) {
        this.settingsService = settingsService;
    }

    @GetMapping
    public String viewSettings(Model model) {
        model.addAttribute("settings", settingsService.getSettings());
        return "settings/form";
    }

    @PostMapping
    public String updateSettings(@ModelAttribute AppSettings settings, RedirectAttributes redirectAttributes) {
        settingsService.updateSettings(settings);
        redirectAttributes.addFlashAttribute("message", "Settings updated successfully");
        return "redirect:/settings";
    }
}

