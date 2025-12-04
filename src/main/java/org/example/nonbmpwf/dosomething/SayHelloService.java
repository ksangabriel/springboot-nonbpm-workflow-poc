package org.example.nonbmpwf.dosomething;

import org.example.nonbmpwf.approval.aop.ApprovalExternalRef;
import org.example.nonbmpwf.approval.aop.ApprovalPayload;
import org.example.nonbmpwf.approval.aop.ApprovalRequester;
import org.example.nonbmpwf.approval.aop.SubmitForApproval;
import org.example.nonbmpwf.approval.domain.ApprovalRequest;
import org.example.nonbmpwf.dosomething.command.SayHelloCommandPayload;
import org.springframework.stereotype.Service;

@Service
public class SayHelloService {

    @SubmitForApproval(commandName = "SayHelloCommandHandler")
    public ApprovalRequest sayHello(
            @ApprovalRequester String requester,
            @ApprovalExternalRef String externalRef,
            @ApprovalPayload SayHelloCommandPayload payload
    ) {
        // Body can stay empty; aspect will handle it
        return null;
    }
}