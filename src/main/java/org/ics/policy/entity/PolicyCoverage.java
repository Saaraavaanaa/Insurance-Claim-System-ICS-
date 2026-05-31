package org.ics.policy.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "policy_coverage")
public class PolicyCoverage
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long coverageId;
    @ManyToOne
    @JoinColumn(name = "policy_id")
    private Policies policy;
    private String coverageType;
    private Long coverageLimit;
    private int waitingPeriodDays;
    private LocalDateTime createdAt;

    public PolicyCoverage() {
    }

    public PolicyCoverage(Policies policy, String coverageType, Long coverageLimit, int waitingPeriodDays) {
        this.policy = policy;
        this.coverageType = coverageType;
        this.coverageLimit = coverageLimit;
        this.waitingPeriodDays = waitingPeriodDays;
    }

    public Long getCoverageId() {
        return coverageId;
    }

    public void setCoverageId(Long coverageId) {
        this.coverageId = coverageId;
    }

    public Policies getPolicy() {
        return policy;
    }

    public void setPolicy(Policies policy) {
        this.policy = policy;
    }

    public String getCoverageType() {
        return coverageType;
    }

    public void setCoverageType(String coverageType) {
        this.coverageType = coverageType;
    }

    public Long getCoverageLimit() {
        return coverageLimit;
    }

    public void setCoverageLimit(Long coverageLimit) {
        this.coverageLimit = coverageLimit;
    }

    public int getWaitingPeriodDays() {
        return waitingPeriodDays;
    }

    public void setWaitingPeriodDays(int waitingPeriodDays) {
        this.waitingPeriodDays = waitingPeriodDays;
    }

     public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
    }

}
