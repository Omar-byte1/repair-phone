package com.repairphone.controller;

import com.repairphone.model.RepairRequest;
import com.repairphone.service.RepairRequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/repair-phone/repair")
public class RepairDashboardController {
    @Autowired
    private RepairRequestService repairRequestService;

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("repairRequests", repairRequestService.getAllRepairRequests());
        return "repair/dashboard";
    }

    @GetMapping("/generate-code/{id}")
    public String showGeneratedCode(@PathVariable Long id, Model model) {
        RepairRequest repairRequest = repairRequestService.generateTrackingCode(id);
        model.addAttribute("repairRequest", repairRequest);
        return "repair/generated-code";
    }

    @PostMapping("/update-status/{id}")
    @ResponseBody
    public String updateStatus(@PathVariable Long id, @RequestParam String status) {
        RepairRequest repairRequest = repairRequestService.updateStatus(id, status);
        return repairRequest.getStatus().toString();
    }
} 