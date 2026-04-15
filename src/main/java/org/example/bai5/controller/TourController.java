package org.example.bai5.controller;

import jakarta.validation.Valid;
import org.example.bai5.model.TourDTO;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/")
public class TourController {
    @GetMapping
    public String showForm(Model model) {
        model.addAttribute("tour", new TourDTO());
        return "tour-form";
    }

    @PostMapping("/save")
    public String saveTour(@Valid @ModelAttribute("tour") TourDTO tour,
                           BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "tour-form";
        }
        return "redirect:/";
    }
}
