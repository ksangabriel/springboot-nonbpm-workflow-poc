package org.example.nonbmpwf.approval.command;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Component
public class CommandHandlerRegistry {

    private final Map<String, ApprovalCommandHandler> handlers = new HashMap<>();

    public CommandHandlerRegistry(List<ApprovalCommandHandler> handlerList) {
        for (ApprovalCommandHandler handler : handlerList) {
            String key = handler.getCommandName();
            if (handlers.containsKey(key)) {
                throw new IllegalStateException("Duplicate handler for commandName: " + key);
            }
            handlers.put(key, handler);
            log.info("Registered approval command handler for commandName={}", key);
        }
    }

    public ApprovalCommandHandler getHandler(String commandName) {
        ApprovalCommandHandler handler = handlers.get(commandName);
        if (handler == null) {
            throw new IllegalStateException("No handler registered for commandName: " + commandName);
        }
        return handler;
    }
}