package org.example.nonbmpwf.approval.repository;

import org.example.nonbmpwf.approval.domain.ApprovalRequest;
import org.example.nonbmpwf.approval.domain.ApprovalStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ApprovalRequestRepository extends JpaRepository<ApprovalRequest, UUID> {

    List<ApprovalRequest> findByStatus(ApprovalStatus status);
    List<ApprovalRequest> findByApprover(String approver);
    List<ApprovalRequest> findByRequester(String requester);


}