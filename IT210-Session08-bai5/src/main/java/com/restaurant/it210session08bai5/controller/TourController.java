package com.restaurant.it210session08bai5.controller;

import com.restaurant.it210session08bai5.dto.TourDto;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/tour")
public class TourController {

    @GetMapping("/create")
    public String showForm(Model model) {
        model.addAttribute("tour", new TourDto());
        return "create-tour";
    }

    @GetMapping("/success")
    public String success() {
        return "success";
    }

    @PostMapping("/create")
    public String create(
            @Valid @ModelAttribute("tour") TourDto tour,
            BindingResult result) {

        if (result.hasErrors()) {
            return "create-tour";
        }

        return "redirect:/tour/success";
    }
}