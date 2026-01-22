 package com.company.approvalsystem.application.workflow;

import com.company.approvalsystem.domain.enums.ApprovalStatus;
import com.company.approvalsystem.domain.enums.Role;
import org.springframework.stereotype.Component;

@Component
public class ApprovalStateMachine {

    public void validateTransition(
            ApprovalStatus current,
            ApprovalStatus target,
            Role role
    ) {

     
        if (current == ApprovalStatus.CREATED
                && target == ApprovalStatus.UNDER_REVIEW
                && role == Role.ROLE_MANAGER) {
            return;
        }

  
        if (current == ApprovalStatus.UNDER_REVIEW
                && target == ApprovalStatus.APPROVED
                && role == Role.ROLE_ADMIN) {
            return;
        }

     
        if (target == ApprovalStatus.REJECTED
                && (role == Role.ROLE_MANAGER || role == Role.ROLE_ADMIN)) {
            return;
        }

     
        throw new IllegalStateException(
                "Invalid status transition: "
                        + current + " -> " + target
                        + " for role " + role
        );
    }
}
