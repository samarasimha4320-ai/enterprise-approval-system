 package com.company.approvalsystem.domain.repository;

import com.company.approvalsystem.domain.entity.ApprovalRequest;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ApprovalRequestRepository extends JpaRepository<ApprovalRequest, Long> {

    List<ApprovalRequest> findByRequestedBy(String username);

    List<ApprovalRequest> findByStatus(String status);
}
