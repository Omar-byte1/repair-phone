package com.repairphone.controller;

import com.repairphone.model.User;
import com.repairphone.model.UserRole;
import com.repairphone.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import javax.servlet.http.HttpSession;
import java.util.Optional;

@Controller
@RequestMapping("/repair-phone")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/login")
    public String showLoginPage() {
        return "auth/login";
    }

    @PostMapping("/login")
    public String processLogin(@RequestParam String username,
                             @RequestParam String password,
                             Model model,
                             HttpSession session) {
        Optional<User> userOpt = userRepository.findByUsername(username);
        if (userOpt.isPresent() && userOpt.get().getPassword().equals(password)) {
            User user = userOpt.get();
            session.setAttribute("loggedInUser", user);
            if (user.getRole() == UserRole.ADMIN) {
                return "redirect:/repair-phone/admin/dashboard";
            } else if (user.getRole() == UserRole.REPAIR_PERSON) {
                return "redirect:/repair-phone/repair/dashboard";
            }
        }
        model.addAttribute("error", "Invalid username or password");
        return "auth/login";
    }
} 