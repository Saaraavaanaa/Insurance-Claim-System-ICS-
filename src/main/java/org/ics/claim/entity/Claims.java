package org.ics.claim.entity;

import jakarta.persistence.*;
import org.ics.auth.entity.User;
import org.ics.claim.enums.ClaimStatus;
import org.ics.policy.entity.Policies;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "claims" , indexes = {
        @Index(name = "idx_claim_number", columnList = "claimNumber"),
        @Index(name = "idx_customer_id", columnList = "user_id"),
        @Index(name = "idx_current_status", columnList = "currentStatus"),
        @Index(name ="idx_created_at", columnList = "createdAt"),
        @Index(name="idx_claim_customer_status", columnList = "user_id, currentStatus")
})
public class Claims {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    @Column(name = "claim_id")
    private Long id;

    @Column(name = "claim_number")
    private String claimNumber;

    @ManyToOne
    @JoinColumn(name = "policy_id")
    private Policies policies;

    @ManyToOne
    @JoinColumn(name ="user_id")
    private User users;

    @Column(name = "hospital_name")
    private String hospitalName;

    @Column(name = "claim_type")
    private String claimType;

    @Column(name = "requested_amount")
    private Long requestedAmount;

    @Column(name = "approved_amount")
    private Long approvedAmount;

    @Enumerated(EnumType.STRING)
    @Column(name = "current_status")
    private ClaimStatus currentStatus;

    @Column(name = "admission_date")
    private LocalDate admissionDate ;

    @Column(name = "discharge_date")
    private LocalDate dischargeDate;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    public Claims(){

    }
    public Claims(Policies policies, User users, String hospitalName, String claimType, Long requestedAmount, Long approvedAmount, ClaimStatus currentStatus, LocalDate admissionDate, LocalDate dischargeDate) {
        this.policies = policies;
        this.users = users;
        this.hospitalName = hospitalName;
        this.claimType = claimType;
        this.requestedAmount = requestedAmount;
        this.approvedAmount = approvedAmount;
        this.currentStatus = currentStatus;
        this.admissionDate = admissionDate;
        this.dischargeDate = dischargeDate;
    }
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getClaimNumber() {
        return claimNumber;
    }

    public void setClaimNumber(String claimNumber) {
        this.claimNumber = claimNumber;
    }

    public Policies getPolicies() {
        return policies;
    }

    public void setPolicies(Policies policies) {
        this.policies = policies;
    }

    public User users() {
        return users;
    }

    public void setUsers(User users) {
        this.users = users;
    }

    public String getHospitalName() {
        return hospitalName;
    }

    public void setHospitalName(String hospitalName) {
        this.hospitalName = hospitalName;
    }

    public String getClaimType() {
        return claimType;
    }

    public void setClaimType(String claimType) {
        this.claimType = claimType;
    }

    public Long getRequestedAmount() {
        return requestedAmount;
    }

    public void setRequestedAmount(Long requestedAmount) {
        this.requestedAmount = requestedAmount;
    }

    public Long getApprovedAmount() {
        return approvedAmount;
    }

    public void setApprovedAmount(Long approvedAmount) {
        this.approvedAmount = approvedAmount;
    }

    public ClaimStatus getCurrentStatus() {
        return currentStatus;
    }

    public void setCurrentStatus(ClaimStatus currentStatus) {
        this.currentStatus = currentStatus;
    }

    public LocalDate getAdmissionDate() {
        return admissionDate;
    }

    public void setAdmissionDate(LocalDate admissionDate) {
        this.admissionDate = admissionDate;
    }
    public LocalDate getDischargeDate() {
        return dischargeDate;
    }

    public void setDischargeDate(LocalDate dischargeDate) {
        this.dischargeDate = dischargeDate;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    @PreUpdate
    public void preUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

}
