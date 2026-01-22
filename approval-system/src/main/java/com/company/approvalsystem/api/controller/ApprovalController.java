package com.company.approvalsystem.api.controller;

import com.company.approvalsystem.application.service.ApprovalService;
import com.company.approvalsystem.domain.entity.ApprovalRequest;
import com.company.approvalsystem.domain.enums.Role;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/approvals")
@CrossOrigin(origins = "http://localhost:5173")
public class ApprovalController {

    private final ApprovalService service;

    public ApprovalController(ApprovalService service) {
        this.service = service;
    }

    // CREATE
    @PostMapping
    public ApprovalRequest create(@RequestBody ApprovalRequest request) {
        return service.createRequest(request);
    }

    // GET ALL
    @GetMapping
    public List<ApprovalRequest> getAll() {
        return service.getAllRequests();
    }

    // MANAGER REVIEW
    @PutMapping("/{id}/review")
    public ApprovalRequest managerReview(
            @PathVariable Long id,
            @RequestParam String approver,
            @RequestParam Role role) {

        return service.managerReview(id, approver, role);
    }

    // ✅ ADMIN APPROVE
    @PutMapping("/{id}/approve")
    public ApprovalRequest adminApprove(
            @PathVariable Long id,
            @RequestParam String approver,
            @RequestParam Role role) {

        return service.adminApprove(id, approver, role);
    }

    // ✅ ADMIN REJECT
    @PutMapping("/{id}/reject")
    public ApprovalRequest adminReject(
            @PathVariable Long id,
            @RequestParam String approver,
            @RequestParam Role role) {

        return service.adminReject(id, approver, role);
    }
}
