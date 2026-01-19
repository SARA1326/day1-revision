package com.example.day1revision;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
@Controller
public class home {
    @GetMapping("/")
    public String root() {
        return "page";
    }
    @GetMapping("/home")
    public String home() {
        return "home";
    }
    @GetMapping("/about")
    public String about() {
        return "about";
    }
}