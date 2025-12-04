package org.example.nonbmpwf.dosomething;

import org.example.nonbmpwf.approval.aop.ApprovalExternalRef;
import org.example.nonbmpwf.approval.aop.ApprovalPayload;
import org.example.nonbmpwf.approval.aop.ApprovalRequester;
import org.example.nonbmpwf.approval.aop.SubmitForApproval;
import org.example.nonbmpwf.approval.domain.ApprovalRequest;
import org.example.nonbmpwf.dosomething.command.SayHelloCommandPayload;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/say")
public class SayHelloController {
    private final SayHelloService sayHelloService;

    public SayHelloController(SayHelloService sayHelloService) {
        this.sayHelloService = sayHelloService;
    }

    @GetMapping("/hello")
    public String sayHello() {

        SayHelloCommandPayload sayHelloCommandPayload = new SayHelloCommandPayload();
        sayHelloCommandPayload.setMessage("Hello World");

        sayHelloService.sayHello("karl", "123", sayHelloCommandPayload);
        return "Hello from Spring Boot! This is a simple GET mapping.";
    }



}
