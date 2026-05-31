package org.ics.workflow.service;

import org.ics.claim.entity.Claims;
import org.ics.workflow.entity.WorkflowAudit;
import org.ics.workflow.entity.WorkflowState;
import org.ics.workflow.repository.WorkflowAuditRepository;
import org.ics.workflow.repository.WorkflowStateRepository;
import org.springframework.stereotype.Service;

@Service
public class WorkflowService
{
    private final WorkflowStateRepository workflowStateRepository;
    private final WorkflowAuditRepository workflowAuditRepository;

    public WorkflowService(WorkflowStateRepository workflowStateRepository, WorkflowAuditRepository workflowAuditRepository) {
        this.workflowStateRepository = workflowStateRepository;
        this.workflowAuditRepository = workflowAuditRepository;
    }
    public WorkflowState updateWorkflow(Claims claim, String newState, String actionTaken, String actionBy)
    {

        WorkflowState workflowState =
                workflowStateRepository.findByClaim(claim);

        String previousState = null;

        if (workflowState != null) {

            previousState = workflowState.getCurrentState();
            workflowState.setPreviousState(previousState);
            workflowState.setCurrentState(newState);
            workflowState = workflowStateRepository.save(workflowState);


        } else {
            WorkflowState newWorkflowState = new WorkflowState();
            newWorkflowState.setClaim(claim);
            newWorkflowState.setCurrentState(newState);
            workflowState = workflowStateRepository.save(newWorkflowState);

        }


        WorkflowAudit workflowAudit = new WorkflowAudit();
        workflowAudit.setClaim(claim);
        workflowAudit.setActionTaken(actionTaken);
        workflowAudit.setActionBy(actionBy);
        workflowAudit.setFromState(previousState);
        workflowAudit.setToState(newState);
        workflowAudit.setWorkflowState(workflowState);

        workflowAuditRepository.save(workflowAudit);

        return workflowState;
    }
}
