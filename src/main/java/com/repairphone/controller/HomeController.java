package com.repairphone.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping({"/", "/repair-phone", "/repair-phone/"})
    public String home() {
        return "index";
    }
} 