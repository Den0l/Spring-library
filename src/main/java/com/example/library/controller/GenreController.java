package com.example.library.controller;

import com.example.library.entity.Genre;
import com.example.library.service.GenreService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/genres")
public class GenreController {

    @Autowired
    private GenreService genreService;

    @GetMapping
    public String listGenres(Model model) {
        model.addAttribute("genres", genreService.findAll());
        return "genres/list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("genre", new Genre());
        return "genres/add";
    }

    @PostMapping("/add")
    public String addGenre(@Valid @ModelAttribute Genre genre, BindingResult result) {
        if (result.hasErrors()) {
            return "genres/add";
        }
        genreService.save(genre);
        return "redirect:/genres";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        Genre genre = genreService.findById(id)
                .orElseThrow(() -> new RuntimeException("Genre not found with id: " + id));
        model.addAttribute("genre", genre);
        return "genres/edit";
    }

    @PostMapping("/edit/{id}")
    public String updateGenre(@PathVariable("id") Long id, @Valid @ModelAttribute Genre genre, BindingResult result) {
        if (result.hasErrors()) {
            return "genres/edit";
        }
        genreService.update(id, genre);
        return "redirect:/genres";
    }

    @GetMapping("/delete/{id}")
    public String deleteGenre(@PathVariable("id") Long id) {
        genreService.deleteById(id);
        return "redirect:/genres";
    }
}