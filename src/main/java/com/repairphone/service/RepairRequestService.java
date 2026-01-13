package com.repairphone.service;

import com.repairphone.model.RepairRequest;
import com.repairphone.model.RepairStatus;
import com.repairphone.repository.RepairRequestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class RepairRequestService {

    @Autowired
    private RepairRequestRepository repairRequestRepository;

    public List<RepairRequest> getAllRepairRequests() {
        return repairRequestRepository.findAll();
    }

    public Optional<RepairRequest> getRepairRequestById(Long id) {
        return repairRequestRepository.findById(id);
    }

    public RepairRequest createRepairRequest(RepairRequest repairRequest) {
        return repairRequestRepository.save(repairRequest);
    }

    public RepairRequest updateRepairRequest(Long id, RepairRequest updatedRequest) {
        return repairRequestRepository.findById(id)
                .map(existingRequest -> {
                    existingRequest.setCustomerName(updatedRequest.getCustomerName());
                    existingRequest.setPhoneModel(updatedRequest.getPhoneModel());
                    existingRequest.setIssueDescription(updatedRequest.getIssueDescription());
                    existingRequest.setContactNumber(updatedRequest.getContactNumber());
                    existingRequest.setEmail(updatedRequest.getEmail());
                    existingRequest.setStatus(updatedRequest.getStatus());
                    return repairRequestRepository.save(existingRequest);
                })
                .orElseThrow(() -> new RuntimeException("Repair request not found with id: " + id));
    }

    public void deleteRepairRequest(Long id) {
        repairRequestRepository.deleteById(id);
    }

    public RepairRequest generateTrackingCode(Long id) {
        RepairRequest repairRequest = repairRequestRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Repair request not found"));
        
        if (repairRequest.getTrackingCode() == null) {
            String trackingCode = generateUniqueTrackingCode(repairRequest);
            repairRequest.setTrackingCode(trackingCode);
            return repairRequestRepository.save(repairRequest);
        }
        return repairRequest;
    }

    public RepairRequest updateStatus(Long id, String status) {
        RepairRequest repairRequest = repairRequestRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Repair request not found"));
        
        repairRequest.setStatus(RepairStatus.valueOf(status.toUpperCase()));
        return repairRequestRepository.save(repairRequest);
    }

    public RepairRequest findByTrackingCode(String trackingCode) {
        return repairRequestRepository.findByTrackingCode(trackingCode)
                .orElse(null);
    }

    private String generateUniqueTrackingCode(RepairRequest repairRequest) {
        String baseCode = repairRequest.getCustomerName().substring(0, Math.min(3, repairRequest.getCustomerName().length()))
                + repairRequest.getId();
        return baseCode + "-" + UUID.randomUUID().toString().substring(0, 4);
    }
} 