package org.example.nonbmpwf.approval.aop;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.example.nonbmpwf.approval.domain.ApprovalRequest;
import org.example.nonbmpwf.approval.service.ApprovalRequestService;
import org.springframework.stereotype.Component;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;

@Aspect
@Component
@Slf4j
@RequiredArgsConstructor
public class ApprovalSubmissionAspect {

    private final ApprovalRequestService approvalRequestService;

    @Around("@annotation(submitForApproval)")
    public <T> Object submitForApproval(ProceedingJoinPoint pjp,
                                    SubmitForApproval submitForApproval) throws Throwable {

        log.debug("dddd");
        MethodSignature methodSignature = (MethodSignature) pjp.getSignature();
        Method method = methodSignature.getMethod();
        Object[] args = pjp.getArgs();
        Annotation[][] paramAnnotations = method.getParameterAnnotations();

        T payload = null;
        String approver = null;
        String externalRef = null;
        String requesterComment = null;
        String requester = null;

        // Extract values based on parameter annotations
        for (int i = 0; i < paramAnnotations.length; i++) {
            for (Annotation a : paramAnnotations[i]) {
                if (a instanceof ApprovalPayload) {
                    payload = (T) args[i];
                } else if (a instanceof ApprovalExternalRef) {
                    externalRef = (String) args[i];
                } else if (a instanceof ApprovalRequester) {
                    requester = (String) args[i];
                }
            }
        }

        if (payload == null) {
            throw new IllegalStateException(
                    "No parameter annotated with @ApprovalPayload found on method " + method.getName()
            );
        }
//        if (approver == null || approver.isBlank()) {
//            throw new IllegalStateException(
//                    "No parameter annotated with @ApprovalApprover (or empty approver) on method "
//                            + method.getName()
//            );
//        }
        if (requester == null || requester.isBlank()) {
            // In a real app you might take this from SecurityContext instead
            throw new IllegalStateException(
                    "No parameter annotated with @ApprovalRequester (or empty requester) on method "
                            + method.getName()
            );
        }


            // Call your existing service. This is the key line.
        ApprovalRequest approvalRequest = approvalRequestService.submitRequest(
                requester,
                externalRef,
                submitForApproval.commandName(),
                payload
        );

        // IMPORTANT: we DO NOT execute the original method.
        // We just return the ApprovalRequest created by the service.
        return approvalRequest;
    }
}
