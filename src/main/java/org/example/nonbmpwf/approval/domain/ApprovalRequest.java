package org.example.nonbmpwf.approval.domain;

import jakarta.persistence.*;
import lombok.Data;

import java.time.Instant;
import java.util.UUID;

@Data
@Entity
@Table(name = "approval_request")
public class ApprovalRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID) // Key Annotation
    private UUID id;

    @Column(name = "WORKFLOW_NAME", length = 200)
    private String workflowName = "default";

    @Column(name = "COMMAND_NAME", nullable = false, length = 255)
    private String commandName;

    @Lob
    @Column(name = "COMMAND_PAYLOAD", nullable = false)
    private String commandPayload;   // JSON

    @Enumerated(EnumType.STRING)
    @Column(name = "STATUS", nullable = false, length = 20)
    private ApprovalStatus status;

    @Column(name = "REQUESTER", length = 200)
    private String requester;

    @Column(name = "REQUESTER_COMMENT", length = 1000)
    private String requesterComment;

    @Column(name = "APPROVER", length = 200)
    private String approver;

    @Column(name = "CREATED_AT")
    private Instant createdAt;

    @Column(name = "UPDATED_AT")
    private Instant updatedAt;

    // E.g., INC ticket
    @Column(name = "EXTERNAL_REFERENCE", length = 200)
    private String externalReference;

    @Column(name = "APPROVER_COMMENT", length = 1000)
    private String approverComment;


    @Lob
    @Column(name = "COMMAND_RESPONSE")
    private String response; // your generic response JSON / text

    @Column(name = "COMMAND_EXECUTION_ERROR_MESSAGE", length = 2000)
    private String executionErrorMessage;

    @Column(name = "COMMAND_EXECUTED_AT")
    private Instant executedAt;
    /**
     * For optimistic lock
     */
    @Version
    private Integer version;
}