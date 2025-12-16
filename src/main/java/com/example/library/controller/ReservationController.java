package com.example.library.controller;

import com.example.library.entity.Reservation;
import com.example.library.service.ReservationService;
import com.example.library.service.BookService;
import com.example.library.service.MemberService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/reservations")
public class ReservationController {

    @Autowired
    private ReservationService reservationService;

    @Autowired
    private BookService bookService;

    @Autowired
    private MemberService memberService;

    @GetMapping
    public String listReservations(Model model) {
        model.addAttribute("reservations", reservationService.findAll());
        return "reservations/list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("reservation", new Reservation());
        model.addAttribute("books", bookService.findAll());
        model.addAttribute("members", memberService.findAll());
        return "reservations/add";
    }

    @PostMapping("/add")
    public String addReservation(@Valid @ModelAttribute Reservation reservation, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("books", bookService.findAll());
            model.addAttribute("members", memberService.findAll());
            return "reservations/add";
        }
        reservationService.save(reservation);
        return "redirect:/reservations";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        Reservation reservation = reservationService.findById(id)
                .orElseThrow(() -> new RuntimeException("Reservation not found with id: " + id));
        model.addAttribute("reservation", reservation);
        model.addAttribute("books", bookService.findAll());
        model.addAttribute("members", memberService.findAll());
        return "reservations/edit";
    }

    @PostMapping("/edit/{id}")
    public String updateReservation(@PathVariable("id") Long id, @Valid @ModelAttribute Reservation reservation, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("books", bookService.findAll());
            model.addAttribute("members", memberService.findAll());
            return "reservations/edit";
        }
        reservationService.update(id, reservation);
        return "redirect:/reservations";
    }

    @GetMapping("/delete/{id}")
    public String deleteReservation(@PathVariable("id") Long id) {
        reservationService.deleteById(id);
        return "redirect:/reservations";
    }
}