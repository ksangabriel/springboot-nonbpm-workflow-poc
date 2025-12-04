package org.example.nonbmpwf.approval.aop;

import java.lang.annotation.*;

@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface SubmitForApproval {
    /**
     * Optional logical name of the workflow.
     */
    String workflowName() default "default";

    /**
     * Command name that will go into ApprovalRequest.commandName.
     */
    String commandName();
}
