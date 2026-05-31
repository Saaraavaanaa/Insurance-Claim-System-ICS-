package org.ics.workflow.entity;

import jakarta.persistence.*;
import org.ics.claim.entity.Claims;

import java.time.LocalDateTime;

@Entity
@Table(name = "workflow_state")
public class WorkflowState
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long workflowId;
    @OneToOne
    @JoinColumn(name = "claim_id")
    private Claims claim;
    private String currentState;
    private String previousState;
    private LocalDateTime stateUpadatedAt;

    public WorkflowState() {
    }

    public WorkflowState(Claims claim, String currentState, String previousState, LocalDateTime stateUpadatedAt) {
        this.claim = claim;
        this.currentState = currentState;
        this.previousState = previousState;
    }

    public Long getWorkflowId() {
        return workflowId;
    }
    public Claims getClaim() {
        return claim;
    }
    public String getCurrentState() {
        return currentState;
    }
    public String getPreviousState() {
        return previousState;
    }
    public LocalDateTime getStateUpadatedAt() {
        return stateUpadatedAt;
    }
    public void setClaim(Claims claim) {
        this.claim = claim;
    }
    public void setCurrentState(String currentState) {
        this.currentState = currentState;
    }
    public void setPreviousState(String previousState) {
        this.previousState = previousState;
    }
    @PrePersist
    public void prePersist() {
        this.stateUpadatedAt = LocalDateTime.now();
    }
    @PreUpdate
    public void preUpdate() {
        this.stateUpadatedAt = LocalDateTime.now();
    }

}
