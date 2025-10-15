package com.example.kickoff.controller;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;


@Controller
public class WelcomeController {
    
    @GetMapping("/welcome")
    public String showWelcomePage(Model model) {
        model.addAttribute("message", " HELLO Welcome!");
        return "welcome"; // This refers to welcome.html in src/main/resources/templates
    }
}
