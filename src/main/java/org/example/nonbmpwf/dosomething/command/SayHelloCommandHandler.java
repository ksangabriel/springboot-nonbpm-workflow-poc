package org.example.nonbmpwf.dosomething.command;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.nonbmpwf.approval.command.ApprovalCommandHandler;
import org.example.nonbmpwf.approval.domain.ApprovalRequest;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class SayHelloCommandHandler implements ApprovalCommandHandler<SayHelloCommandPayload> {

    ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public String getCommandName() {
        return "SayHelloCommandHandler";
    }

    @Override
    public void handle(ApprovalRequest request, SayHelloCommandPayload payload) {
        String jsonString = null;
        try {
            jsonString = objectMapper.writeValueAsString(payload);
            log.info("Executing SayHelloCommandHandler {}",jsonString);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }
}
