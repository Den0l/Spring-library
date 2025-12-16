package com.example.library.controller;

import com.example.library.entity.Publisher;
import com.example.library.service.PublisherService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/publishers")
public class PublisherController {

    @Autowired
    private PublisherService publisherService;

    @GetMapping
    public String listPublishers(Model model) {
        model.addAttribute("publishers", publisherService.findAll());
        return "publishers/list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("publisher", new Publisher());
        return "publishers/add";
    }

    @PostMapping("/add")
    public String addPublisher(@Valid @ModelAttribute Publisher publisher, BindingResult result) {
        if (result.hasErrors()) {
            return "publishers/add";
        }
        publisherService.save(publisher);
        return "redirect:/publishers";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        Publisher publisher = publisherService.findById(id)
                .orElseThrow(() -> new RuntimeException("Publisher not found with id: " + id));
        model.addAttribute("publisher", publisher);
        return "publishers/edit";
    }

    @PostMapping("/edit/{id}")
    public String updatePublisher(@PathVariable("id") Long id, @Valid @ModelAttribute Publisher publisher, BindingResult result) {
        if (result.hasErrors()) {
            return "publishers/edit";
        }
        publisherService.update(id, publisher);
        return "redirect:/publishers";
    }

    @GetMapping("/delete/{id}")
    public String deletePublisher(@PathVariable("id") Long id) {
        publisherService.deleteById(id);
        return "redirect:/publishers";
    }
}