package com.repairphone.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/repair-phone")
public class ContactController {
    @GetMapping("/contact")
    public String contactPage() {
        return "contact";
    }

    @GetMapping("/socials")
    public String socialsPage() {
        return "socials";
    }
} 