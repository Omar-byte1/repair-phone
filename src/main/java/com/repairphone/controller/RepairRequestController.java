package com.repairphone.controller;

import com.repairphone.model.RepairRequest;
import com.repairphone.model.RepairStatus;
import com.repairphone.service.RepairRequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/repair-phone/repair-requests")
public class RepairRequestController {

    @Autowired
    private RepairRequestService repairRequestService;

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("repairRequest", new RepairRequest());
        model.addAttribute("statuses", RepairStatus.values());
        return "repair-requests/form";
    }

    @PostMapping
    public String createRepairRequest(@ModelAttribute RepairRequest repairRequest, 
                                    RedirectAttributes redirectAttributes, Model model) {
        try {
            repairRequest.setStatus(RepairStatus.PENDING);
            repairRequestService.createRepairRequest(repairRequest);
            model.addAttribute("successMessage", "Repair request created successfully!");
            model.addAttribute("repairRequest", new RepairRequest());
            model.addAttribute("statuses", RepairStatus.values());
            return "repair-requests/form";
        } catch (Exception e) {
            model.addAttribute("errorMessage", "Error creating repair request: " + e.getMessage());
            model.addAttribute("repairRequest", repairRequest);
            model.addAttribute("statuses", RepairStatus.values());
            return "repair-requests/form";
        }
    }

    @GetMapping("/{id}")
    public String viewRepairRequest(@PathVariable Long id, Model model) {
        try {
            RepairRequest repairRequest = repairRequestService.getRepairRequestById(id)
                    .orElseThrow(() -> new RuntimeException("Repair request not found"));
            model.addAttribute("repairRequest", repairRequest);
            return "repair-requests/view";
        } catch (Exception e) {
            return "redirect:/repair-phone/repair/dashboard";
        }
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        try {
            RepairRequest repairRequest = repairRequestService.getRepairRequestById(id)
                    .orElseThrow(() -> new RuntimeException("Repair request not found"));
            model.addAttribute("repairRequest", repairRequest);
            model.addAttribute("statuses", RepairStatus.values());
            return "repair-requests/form";
        } catch (Exception e) {
            return "redirect:/repair-phone/repair/dashboard";
        }
    }

    @PostMapping("/{id}")
    public String updateRepairRequest(@PathVariable Long id, 
                                    @ModelAttribute RepairRequest repairRequest,
                                    RedirectAttributes redirectAttributes) {
        try {
            repairRequestService.updateRepairRequest(id, repairRequest);
            redirectAttributes.addFlashAttribute("successMessage", "Repair request updated successfully!");
            return "redirect:/repair-phone/repair-requests/" + id;
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Error updating repair request: " + e.getMessage());
            return "redirect:/repair-phone/repair-requests/" + id + "/edit";
        }
    }

    @PostMapping("/{id}/delete")
    public String deleteRepairRequest(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            repairRequestService.deleteRepairRequest(id);
            redirectAttributes.addFlashAttribute("successMessage", "Repair request deleted successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Error deleting repair request: " + e.getMessage());
        }
        return "redirect:/repair-phone/repair/dashboard";
    }
} 