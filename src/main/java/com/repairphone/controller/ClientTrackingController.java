package com.repairphone.controller;

import com.repairphone.model.RepairRequest;
import com.repairphone.service.RepairRequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/repair-phone/track")
public class ClientTrackingController {

    @Autowired
    private RepairRequestService repairRequestService;

    @GetMapping
    public String showTrackingForm() {
        return "client/tracking";
    }

    @PostMapping
    public String trackRepair(@RequestParam String trackingCode, Model model) {
        RepairRequest repairRequest = repairRequestService.findByTrackingCode(trackingCode);
        if (repairRequest != null) {
            model.addAttribute("repairRequest", repairRequest);
            return "client/tracking-result";
        } else {
            model.addAttribute("error", "Invalid tracking code");
            return "client/tracking";
        }
    }
} 