package com.repairphone.controller;

import com.repairphone.model.RepairRequest;
import com.repairphone.service.RepairRequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/repair-phone/payment")
public class PaymentController {

    @Autowired
    private RepairRequestService repairRequestService;

    @GetMapping
    public String showPaymentForm() {
        return "client/payment";
    }

    @GetMapping("/check")
    public String checkPayment(@RequestParam String trackingCode, Model model) {
        RepairRequest repairRequest = repairRequestService.findByTrackingCode(trackingCode);
        if (repairRequest != null) {
            // For demonstration, let's assume total is a fixed value or from repairRequest
            double total = 100.0; // Replace with actual logic if needed
            model.addAttribute("repairRequest", repairRequest);
            model.addAttribute("total", total);
            return "client/payment";
        } else {
            model.addAttribute("error", "Invalid tracking code");
            return "client/payment";
        }
    }
}
