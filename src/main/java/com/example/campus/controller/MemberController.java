package com.example.campus.controller;

import com.example.campus.domain.Member;
import com.example.campus.service.MemberService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;

@Controller
@RequestMapping("/members")
public class MemberController {
    private final MemberService memberService;

    public MemberController(MemberService memberService) {
        this.memberService = memberService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("members", memberService.findAll());
        return "members/list";
    }

    @GetMapping("/new")
    public String newMemberForm(Model model) {
        model.addAttribute("member", new Member());
        return "members/form";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        Optional<Member> member = memberService.findById(id);
        if (member.isPresent()) {
            model.addAttribute("member", member.get());
            return "members/form";
        }
        return "redirect:/members";
    }

    @PostMapping
    public String save(@ModelAttribute Member member, RedirectAttributes redirectAttributes) {
        memberService.save(member);
        redirectAttributes.addFlashAttribute("message", "Member saved successfully");
        return "redirect:/members";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        memberService.deleteById(id);
        redirectAttributes.addFlashAttribute("message", "Member deleted successfully");
        return "redirect:/members";
    }
}

