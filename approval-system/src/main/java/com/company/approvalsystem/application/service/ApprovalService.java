 package com.company.approvalsystem.application.service;

import com.company.approvalsystem.domain.entity.ApprovalRequest;
import com.company.approvalsystem.domain.enums.ApprovalStatus;
import com.company.approvalsystem.domain.enums.Role;
import com.company.approvalsystem.domain.repository.ApprovalRequestRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ApprovalService {

    private final ApprovalRequestRepository repository;

    public ApprovalService(ApprovalRequestRepository repository) {
        this.repository = repository;
    }

    // USER CREATE
    public ApprovalRequest createRequest(ApprovalRequest request) {
        request.setStatus(ApprovalStatus.CREATED);
        request.setApprovedBy(null);
        return repository.save(request);
    }

    // GET ALL
    public List<ApprovalRequest> getAllRequests() {
        return repository.findAll();
    }

    // MANAGER REVIEW
    public ApprovalRequest managerReview(Long id, String approver, Role role) {
        ApprovalRequest req = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Request not found"));

        if (role != Role.ROLE_MANAGER) {
            throw new RuntimeException("Only manager allowed");
        }

        if (req.getStatus() != ApprovalStatus.CREATED) {
            throw new RuntimeException("Request not in CREATED state");
        }

        req.setStatus(ApprovalStatus.UNDER_REVIEW);
        req.setApprovedBy(approver);
        return repository.save(req);
    }

    // ADMIN APPROVE
    public ApprovalRequest adminApprove(Long id, String approver, Role role) {
        ApprovalRequest req = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Request not found"));

        if (role != Role.ROLE_ADMIN) {
            throw new RuntimeException("Only admin allowed");
        }

        if (req.getStatus() != ApprovalStatus.UNDER_REVIEW) {
            throw new RuntimeException("Invalid state");
        }

        req.setStatus(ApprovalStatus.APPROVED);
        req.setApprovedBy(approver);
        return repository.save(req);
    }

    // ADMIN REJECT
    public ApprovalRequest adminReject(Long id, String approver, Role role) {
        ApprovalRequest req = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Request not found"));

        if (role != Role.ROLE_ADMIN) {
            throw new RuntimeException("Only admin allowed");
        }

        if (req.getStatus() != ApprovalStatus.UNDER_REVIEW) {
            throw new RuntimeException("Invalid state");
        }

        req.setStatus(ApprovalStatus.REJECTED);
        req.setApprovedBy(approver);
        return repository.save(req);
    }
}
