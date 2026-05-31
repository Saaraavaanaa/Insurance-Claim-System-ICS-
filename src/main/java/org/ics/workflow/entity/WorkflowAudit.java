package org.ics.workflow.entity;

import jakarta.persistence.*;
import org.ics.claim.entity.Claims;

import java.time.LocalDateTime;

@Entity
@Table(name = "workflow_audit")
public class WorkflowAudit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name = "workflow_id")
    private WorkflowState workflowState;
    private String actionTaken;
    private String actionBy;
    @ManyToOne
    @JoinColumn(name = "claim_id")
    private Claims claim;
    private String fromState;
    private String toState;
    private LocalDateTime actionTimestamp;

    public WorkflowAudit() {
    }

    public WorkflowAudit(WorkflowState workflowState, String actionTaken, String actionBy, Claims claim, String fromState, String toState) {
        this.workflowState = workflowState;
        this.actionTaken = actionTaken;
        this.actionBy = actionBy;
        this.claim = claim;
        this.fromState = fromState;
        this.toState = toState;
    }

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public WorkflowState getWorkflowState() {
        return workflowState;
    }
    public void setWorkflowState(WorkflowState workflowState) {
        this.workflowState = workflowState;
    }
    public String getActionTaken() {
        return actionTaken;
    }
    public void setActionTaken(String actionTaken) {
        this.actionTaken = actionTaken;
    }
    public String getActionBy() {
        return actionBy;
    }
    public void setActionBy(String actionBy) {
        this.actionBy = actionBy;
    }
    public Claims getClaim() {
        return claim;
    }
    public void setClaim(Claims claim) {
        this.claim = claim;
    }
    public String getFromState() {
        return fromState;
    }
    public void setFromState(String fromState) {
        this.fromState = fromState;
    }
    public String getToState() {
        return toState;
    }
    public void setToState(String toState) {
        this.toState = toState;
    }
    public LocalDateTime getActionTimestamp() {
        return actionTimestamp;
    }
    @PrePersist
    public void prePersist() {
        this.actionTimestamp = LocalDateTime.now();
    }
}
