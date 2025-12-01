package com.example.campus.controller;

import com.example.campus.domain.Loan;
import com.example.campus.service.BookService;
import com.example.campus.service.LoanService;
import com.example.campus.service.MemberService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;

@Controller
@RequestMapping("/loans")
public class LoanController {
    private final LoanService loanService;
    private final BookService bookService;
    private final MemberService memberService;

    public LoanController(LoanService loanService, BookService bookService, MemberService memberService) {
        this.loanService = loanService;
        this.bookService = bookService;
        this.memberService = memberService;
    }

    @GetMapping
    public String listActive(Model model) {
        model.addAttribute("loans", loanService.findActiveLoans());
        return "loans/list";
    }

    @GetMapping("/overdue")
    public String listOverdue(Model model) {
        model.addAttribute("loans", loanService.findOverdueLoans(LocalDate.now()));
        return "loans/overdue";
    }

    @GetMapping("/new")
    public String newLoanForm(Model model) {
        model.addAttribute("loan", new Loan());
        model.addAttribute("books", bookService.findAll());
        model.addAttribute("members", memberService.findAll());
        return "loans/form";
    }

    @PostMapping
    public String create(@RequestParam Long bookId, @RequestParam Long memberId, RedirectAttributes redirectAttributes) {
        try {
            loanService.createLoan(bookId, memberId);
            redirectAttributes.addFlashAttribute("message", "Loan created successfully");
        } catch (IllegalStateException e) {
            redirectAttributes.addFlashAttribute("error", "Failed to create loan: " + e.getMessage());
            redirectAttributes.addFlashAttribute("error", "Unable to process loan request");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("error", "Invalid book or member");
        }
        return "redirect:/loans";
    }

    @PostMapping("/{id}/return")
    public String returnLoan(@PathVariable Long id, @RequestParam(required = false) LocalDate returnDate, RedirectAttributes redirectAttributes) {
        try {
            loanService.returnLoan(id, returnDate);
            redirectAttributes.addFlashAttribute("message", "Loan returned successfully");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("error", "Loan not found");
        }
        return "redirect:/loans";
    }
}

