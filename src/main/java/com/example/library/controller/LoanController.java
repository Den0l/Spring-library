package com.example.library.controller;

import com.example.library.entity.Loan;
import com.example.library.service.LoanService;
import com.example.library.service.BookService;
import com.example.library.service.MemberService;
import com.example.library.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/loans")
public class LoanController {

    @Autowired
    private LoanService loanService;

    @Autowired
    private BookService bookService;

    @Autowired
    private MemberService memberService;

    @Autowired
    private EmployeeService employeeService;

    @GetMapping
    public String listLoans(Model model) {
        model.addAttribute("loans", loanService.findAll());
        return "loans/list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("loan", new Loan());
        model.addAttribute("books", bookService.findAll());
        model.addAttribute("members", memberService.findAll());
        model.addAttribute("employees", employeeService.findAll());
        return "loans/add";
    }

    @PostMapping("/add")
    public String addLoan(@Valid @ModelAttribute Loan loan, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("books", bookService.findAll());
            model.addAttribute("members", memberService.findAll());
            model.addAttribute("employees", employeeService.findAll());
            return "loans/add";
        }
        loanService.save(loan);
        return "redirect:/loans";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        Loan loan = loanService.findById(id)
                .orElseThrow(() -> new RuntimeException("Loan not found with id: " + id));
        model.addAttribute("loan", loan);
        model.addAttribute("books", bookService.findAll());
        model.addAttribute("members", memberService.findAll());
        model.addAttribute("employees", employeeService.findAll());
        return "loans/edit";
    }

    @PostMapping("/edit/{id}")
    public String updateLoan(@PathVariable("id") Long id, @Valid @ModelAttribute Loan loan, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("books", bookService.findAll());
            model.addAttribute("members", memberService.findAll());
            model.addAttribute("employees", employeeService.findAll());
            return "loans/edit";
        }
        loanService.update(id, loan);
        return "redirect:/loans";
    }

    @GetMapping("/delete/{id}")
    public String deleteLoan(@PathVariable("id") Long id) {
        loanService.deleteById(id);
        return "redirect:/loans";
    }
}