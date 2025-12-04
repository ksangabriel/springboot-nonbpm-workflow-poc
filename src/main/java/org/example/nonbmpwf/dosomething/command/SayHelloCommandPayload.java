package org.example.nonbmpwf.dosomething.command;

import lombok.Data;
import org.example.nonbmpwf.approval.command.CommandPayload;

@Data
public class SayHelloCommandPayload implements CommandPayload {
    String message;

}
