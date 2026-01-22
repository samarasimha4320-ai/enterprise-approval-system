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

        // STEP 1: CREATED -> UNDER_REVIEW (MANAGER)
        if (current == ApprovalStatus.CREATED
                && target == ApprovalStatus.UNDER_REVIEW
                && role == Role.ROLE_MANAGER) {
            return;
        }

        // STEP 2: UNDER_REVIEW -> APPROVED (ADMIN)
        if (current == ApprovalStatus.UNDER_REVIEW
                && target == ApprovalStatus.APPROVED
                && role == Role.ROLE_ADMIN) {
            return;
        }

        // STEP 3: ANY -> REJECTED (MANAGER or ADMIN)
        if (target == ApprovalStatus.REJECTED
                && (role == Role.ROLE_MANAGER || role == Role.ROLE_ADMIN)) {
            return;
        }

        // ❌ INVALID TRANSITION
        throw new IllegalStateException(
                "Invalid status transition: "
                        + current + " -> " + target
                        + " for role " + role
        );
    }
}
