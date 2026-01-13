package com.repairphone.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/repair-phone/admin")
public class AdminDashboardController {
    @GetMapping("/dashboard")
    public String dashboard() {
        return "admin/dashboard";
    }
} 