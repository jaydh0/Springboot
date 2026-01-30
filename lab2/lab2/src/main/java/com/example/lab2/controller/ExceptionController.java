package com.example.lab2.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ExceptionController {

    @GetMapping("/divide")
    public String divide(@RequestParam int a, @RequestParam int b, Model model) {
        int result = a / b;
        model.addAttribute("result", "Result: " + result);
        return "success";
    }

    @GetMapping("/parse")
    public String parse(@RequestParam String number, Model model) {
        int num = Integer.parseInt(number);
        model.addAttribute("result", "Parsed: " + num);
        return "success";
    }

    @ExceptionHandler(ArithmeticException.class)
    public String handleArithmeticException(ArithmeticException e, Model model) {
        model.addAttribute("error", "Math error: " + e.getMessage());
        return "error";
    }

    @ExceptionHandler(NumberFormatException.class)
    public String handleNumberFormatException(NumberFormatException e, Model model) {
        model.addAttribute("error", "Invalid number format!");
        return "error";
    }
}