package org.ics.scheduler;

import org.ics.async.ClaimWorkflowProcessor;
import org.ics.claim.enums.ClaimStatus;
import org.ics.workflow.entity.WorkflowState;
import org.ics.workflow.repository.WorkflowStateRepository;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@EnableScheduling
public class WorkflowRetryScheduler {

    private final WorkflowStateRepository workflowStateRepository;
    private final ClaimWorkflowProcessor workflowProcessor;

    public WorkflowRetryScheduler(WorkflowStateRepository workflowStateRepository, ClaimWorkflowProcessor workflowProcessor) {
        this.workflowStateRepository = workflowStateRepository;
        this.workflowProcessor = workflowProcessor;
    }

    @Scheduled(fixedDelay = 30000)
    public void retryPendingClaims() {
        System.out.println(
                "Thread : "
                        + Thread.currentThread().getName()
        );

        List<WorkflowState> pendingStates = workflowStateRepository.findByCurrentState(ClaimStatus.DOCUMENT_VERIFICATION_PENDING.toString());

        for (WorkflowState state : pendingStates) {

            workflowProcessor.processClaim(
                    state.getClaim().getId()
            );
        }
    }
}
