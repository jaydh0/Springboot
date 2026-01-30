package com.example.lab2.controller;

import com.example.lab2.exception.ResourceNotFoundException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("title", "Welcome to Spring MVC");
        model.addAttribute("message", "This page is served using Thymeleaf templates.");
        return "home";
    }

    @GetMapping("/about")
    public String about(Model model) {
        model.addAttribute("title", "About Page");
        model.addAttribute("info", "This application demonstrates Spring Web MVC basics.");
        return "about";
    }

    @GetMapping("/method-com.example.lab2.exception")
    public String methodException(@RequestParam(required = false) String name, Model model) {
        try {
            if (name == null || name.isEmpty()) {
                throw new IllegalArgumentException("Name cannot be empty!");
            }
            model.addAttribute("message", "Hello, " + name);
            return "success";
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
            return "error";
        }
    }

    @GetMapping("/user/{id}")
    public String getUser(@PathVariable int id, Model model) {
        if (id <= 0) {
            throw new ResourceNotFoundException("User with ID " + id + " does not exist!");
        }
        model.addAttribute("message", "User ID: " + id);
        return "success";
    }
}