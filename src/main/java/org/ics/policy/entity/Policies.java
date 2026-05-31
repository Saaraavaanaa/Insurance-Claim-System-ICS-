package org.ics.policy.entity;

import jakarta.persistence.*;
import org.ics.auth.entity.User;

import java.time.LocalDate;

@Entity
@Table(name = "policies", indexes = {
        @Index(name = "idx_policy_number", columnList = "policyNumber"),
        @Index(name = "idx_customer_id", columnList = "user_id"),
        @Index(name = "idx_current_status", columnList = "currentStatus"),
        @Index(name ="idx_start_date", columnList = "startDate"),
        @Index(name="idx_end_date", columnList = "endDate"),
        @Index(name="idx_policy_customer_status", columnList = "user_id, currentStatus")
})
public class Policies {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "policy_number", unique = true)
    private String policyNumber;
    @Column(name = "policy_type")
    private String policyType;
    @Column(name = "coverage_amount")
    private Long coverageAmount;
    @Column(name = "used_coverage_amount")
    private Long usedCoverageAmount;
    @Column(name = "premium_amount")
    private Long premiumAmount;
    @Column(name = "start_date")
    private LocalDate startDate;
    @Column(name = "end_date")
    private LocalDate endDate;
    @Column(name = "status")
    private String status ;
    @Column(name = "current_status")
    private String currentStatus;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

     public Policies() {

     }
     public Policies(String policyType, Long coverageAmount, Long usedCoverageAmount, Long premiumAmount, LocalDate startDate, LocalDate endDate, String status, String currentStatus, User user) {
         this.policyType = policyType;
         this.coverageAmount = coverageAmount;
         this.usedCoverageAmount = usedCoverageAmount;
         this.premiumAmount = premiumAmount;
         this.startDate = startDate;
         this.endDate = endDate;
         this.status = status;
         this.currentStatus = currentStatus;
         this.user = user;
     }

    public Long getId() {
        return id;
     }

    public void setId(Long id) {
        this.id = id;
     }

    public String getPolicyNumber() {
        return policyNumber;
     }

    public void setPolicyNumber(String policyNumber) {
        this.policyNumber = policyNumber;
     }

    public String getPolicyType() {
        return policyType;
     }

    public void setPolicyType(String policyType) {
        this.policyType = policyType;
     }

    public Long getCoverageAmount() {
        return coverageAmount;
     }

    public void setCoverageAmount(Long coverageAmount) {
        this.coverageAmount = coverageAmount;
     }

    public Long getUsedCoverageAmount() {
        return usedCoverageAmount;
     }

    public void setUsedCoverageAmount(Long usedCoverageAmount) {
        this.usedCoverageAmount = usedCoverageAmount;
     }

    public Long getPremiumAmount() {
        return premiumAmount;
     }

    public void setPremiumAmount(Long premiumAmount) {
        this.premiumAmount = premiumAmount;
     }

    public LocalDate getStartDate() {
        return startDate;
     }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
     }

    public LocalDate getEndDate() {
        return endDate;
     }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
     }

    public String getStatus() {
        return status;
     }

    public void setStatus(String status) {
        this.status = status;
     }

    public String getCurrentStatus() {
        return currentStatus;
     }

    public void setCurrentStatus(String currentStatus) {
        this.currentStatus = currentStatus;
     }

        public User getUser() {
            return user;
        }

        public void setUser(User user) {
            this.user = user;
        }



}
