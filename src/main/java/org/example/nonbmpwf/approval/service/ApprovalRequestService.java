package org.example.nonbmpwf.approval.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.transaction.Transactional;
import org.example.nonbmpwf.approval.domain.ApprovalRequest;
import org.example.nonbmpwf.approval.domain.ApprovalStatus;
import org.example.nonbmpwf.approval.repository.ApprovalRequestRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Service
public class ApprovalRequestService {

    private final ApprovalRequestRepository repo;
    private final ObjectMapper objectMapper;

    public ApprovalRequestService(ApprovalRequestRepository repo, ObjectMapper objectMapper) {
        this.repo = repo;
        this.objectMapper = objectMapper;
    }

    @Transactional
    public <T> ApprovalRequest submitRequest(String requesterUserId,
                                         String externalReference,
                                         String commandName,
                                         T payload) {

        String json;
        try {
            json = objectMapper.writeValueAsString(payload);
        } catch (JsonProcessingException e) {
            throw new IllegalArgumentException("Invalid payload JSON", e);
        }

        ApprovalRequest req = new ApprovalRequest();
        req.setRequester(requesterUserId);
        req.setCommandName(commandName);
        req.setExternalReference(externalReference);
        req.setCommandPayload(json);
        req.setStatus(ApprovalStatus.PENDING);
        req.setCreatedAt(Instant.now());

        return repo.save(req);
    }

    public List<ApprovalRequest> getPendingForApprover() {
        return repo.findByStatus(ApprovalStatus.PENDING);
    }

    public List<ApprovalRequest> getForRequester(String requesterUserId) {
        return repo.findByRequester(requesterUserId);
    }

    @Transactional
    public ApprovalRequest approve(String id, String currentUserId, String comment) {
        ApprovalRequest req = repo.findById(UUID.fromString(id))
                .orElseThrow(() -> new IllegalArgumentException("Request not found"));

        if (req.getStatus() != ApprovalStatus.PENDING) {
            throw new IllegalStateException("Only PENDING requests can be approved");
        }
        if (!Objects.equals(req.getApprover(), currentUserId)) {
            throw new SecurityException("You are not the configured approver");
        }
        if (Objects.equals(req.getRequester(), currentUserId)) {
            throw new SecurityException("Requester cannot approve own request");
        }

        req.setStatus(ApprovalStatus.APPROVED);
//        req.setDecidedBy(currentUserId);
//        req.setDecidedAt(Instant.now());
//        req.setDecisionComment(comment);
        req.setUpdatedAt(Instant.now());

        // 👉 Here is where you would apply the JSON to the real domain:
        // objectMapper.readTree(req.getPayloadJson()) and update a config table, etc.

        return req;
    }

    @Transactional
    public ApprovalRequest reject(String id, String currentUserId, String comment) {
        ApprovalRequest req = repo.findById(UUID.fromString(id))
                .orElseThrow(() -> new IllegalArgumentException("Request not found"));

        if (req.getStatus() != ApprovalStatus.PENDING) {
            throw new IllegalStateException("Only PENDING requests can be rejected");
        }
        if (!Objects.equals(req.getApprover(), currentUserId)) {
            throw new SecurityException("You are not the configured approver");
        }

        req.setStatus(ApprovalStatus.REJECTED);
//        req.setDecidedBy(currentUserId);
//        req.setDecidedAt(Instant.now());
//        req.setDecisionComment(comment);
        req.setUpdatedAt(Instant.now());

        return req;
    }
}
