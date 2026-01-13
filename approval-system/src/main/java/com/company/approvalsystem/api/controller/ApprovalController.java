 package com.company.approvalsystem.api.controller;

import com.company.approvalsystem.application.service.ApprovalService;
import com.company.approvalsystem.domain.entity.ApprovalRequest;
import com.company.approvalsystem.domain.enums.Role;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/approvals")
public class ApprovalController {

    @Autowired
    private ApprovalService service;

    // STEP 1: CREATE REQUEST (USER)
    @PostMapping
    public ApprovalRequest create(@RequestBody ApprovalRequest request) {
        return service.createRequest(request);
    }

    // STEP 2: GET ALL REQUESTS
    @GetMapping
    public List<ApprovalRequest> getAll() {
        return service.getAllRequests();
    }

    // STEP 3: MOVE TO UNDER_REVIEW (MANAGER)
    @PutMapping("/{id}/review")
    public ApprovalRequest review(
            @PathVariable Long id,
            @RequestParam String approver,
            @RequestParam Role role
    ) {
        return service.review(id, approver, role);
    }

    // STEP 4: APPROVE (ADMIN)
    @PutMapping("/{id}/approve")
    public ApprovalRequest approve(
            @PathVariable Long id,
            @RequestParam String approver,
            @RequestParam Role role
    ) {
        return service.approve(id, approver, role);
    }

    // STEP 5: REJECT
    @PutMapping("/{id}/reject")
    public ApprovalRequest reject(
            @PathVariable Long id,
            @RequestParam String approver,
            @RequestParam Role role
    ) {
        return service.reject(id, approver, role);
    }
}
