package com.example.library.controller;

import com.example.library.entity.Member;
import com.example.library.service.MemberService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/members")
public class MemberController {

    @Autowired
    private MemberService memberService;

    @GetMapping
    public String listMembers(Model model) {
        model.addAttribute("members", memberService.findAll());
        return "members/list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("member", new Member());
        return "members/add";
    }

    @PostMapping("/add")
    public String addMember(@Valid @ModelAttribute Member member, BindingResult result) {
        if (result.hasErrors()) {
            return "members/add";
        }
        memberService.save(member);
        return "redirect:/members";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        Member member = memberService.findById(id)
                .orElseThrow(() -> new RuntimeException("Member not found with id: " + id));
        model.addAttribute("member", member);
        return "members/edit";
    }

    @PostMapping("/edit/{id}")
    public String updateMember(@PathVariable("id") Long id, @Valid @ModelAttribute Member member, BindingResult result) {
        if (result.hasErrors()) {
            return "members/edit";
        }
        memberService.update(id, member);
        return "redirect:/members";
    }

    @GetMapping("/delete/{id}")
    public String deleteMember(@PathVariable("id") Long id) {
        memberService.deleteById(id);
        return "redirect:/members";
    }
}