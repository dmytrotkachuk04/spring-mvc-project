package com.example.task1.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HelloController {

    @GetMapping("/")
    public String greeting(Model model) {
        model.addAttribute("message", "Hello from Spring MVC!");
        return "greeting";
    }
}
