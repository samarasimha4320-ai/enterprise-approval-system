 package com.company.approvalsystem.application.service;

import com.company.approvalsystem.application.workflow.ApprovalStateMachine;
import com.company.approvalsystem.domain.entity.ApprovalRequest;
import com.company.approvalsystem.domain.enums.ApprovalStatus;
import com.company.approvalsystem.domain.enums.Role;
import com.company.approvalsystem.domain.repository.ApprovalRequestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ApprovalService {

    @Autowired
    private ApprovalRequestRepository repository;

    // STEP 1: CREATE
    public ApprovalRequest createRequest(ApprovalRequest request) {
        request.setStatus(ApprovalStatus.CREATED);
        request.setApprovedBy(null);
        return repository.save(request);
    }

    // STEP 2: GET ALL
    public List<ApprovalRequest> getAllRequests() {
        return repository.findAll();
    }

    // STEP 3: REVIEW (MANAGER)
    public ApprovalRequest review(Long id, String approver, Role role) {
        ApprovalRequest request = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Request not found"));

        ApprovalStateMachine.validateTransition(
                request.getStatus(),
                ApprovalStatus.UNDER_REVIEW,
                role
        );

        request.setStatus(ApprovalStatus.UNDER_REVIEW);
        request.setApprovedBy(approver);
        return repository.save(request);
    }

    // STEP 4: APPROVE (ADMIN)
    public ApprovalRequest approve(Long id, String approver, Role role) {
        ApprovalRequest request = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Request not found"));

        ApprovalStateMachine.validateTransition(
                request.getStatus(),
                ApprovalStatus.APPROVED,
                role
        );

        request.setStatus(ApprovalStatus.APPROVED);
        request.setApprovedBy(approver);
        return repository.save(request);
    }

    // STEP 5: REJECT
    public ApprovalRequest reject(Long id, String approver, Role role) {
        ApprovalRequest request = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Request not found"));

        request.setStatus(ApprovalStatus.REJECTED);
        request.setApprovedBy(approver);
        return repository.save(request);
    }
}
