package org.example.nonbmpwf.approval;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/approvals")
public class ApprovalRequestController {
    @GetMapping("/hello")
    public String sayHello() {
        return "Hello from Spring Boot! This is a simple GET mapping.";
    }
}
