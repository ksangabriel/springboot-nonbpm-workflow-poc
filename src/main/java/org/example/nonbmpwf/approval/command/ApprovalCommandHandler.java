package org.example.nonbmpwf.approval.command;

import com.fasterxml.jackson.databind.JsonNode;
import org.example.nonbmpwf.approval.domain.ApprovalRequest;

public interface ApprovalCommandHandler <T extends CommandPayload> {

    /**
     * The command name this handler supports.
     * Must match ApprovalRequest.commandName.
     */
    String getCommandName();

    /**
     * Execute the command using the payload from the approval request.
     */
    void handle(ApprovalRequest request, T payload);
}
