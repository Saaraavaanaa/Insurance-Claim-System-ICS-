package org.ics.payment.entity;

import jakarta.persistence.*;
import org.ics.claim.entity.Claims;

import java.time.LocalDateTime;

@Entity
@Table(name = "payments")
public class Payments {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long paymentId;
    @ManyToOne
    @JoinColumn(name = "claim_id")
    private Claims claim;
    private  String BeneficiaryType;
    private String BeneficiaryAccountNumber;
    private Long paymentAmount;
    private String paymentStatus;
    private LocalDateTime initiatedAt;
    private LocalDateTime completedAt;

    public Payments() {
    }

    public Payments(Claims claim, String beneficiaryType, String beneficiaryAccountNumber, Long paymentAmount, String paymentStatus) {
        this.claim = claim;
        BeneficiaryType = beneficiaryType;
        BeneficiaryAccountNumber = beneficiaryAccountNumber;
        this.paymentAmount = paymentAmount;
        this.paymentStatus = paymentStatus;
    }

    public Long getPaymentId() {
        return paymentId;
    }
    public Claims getClaim() {
        return claim;
    }
    public String getBeneficiaryType() {
        return BeneficiaryType;
    }
    public String getBeneficiaryAccountNumber() {
        return BeneficiaryAccountNumber;
    }
    public Long getPaymentAmount() {
        return paymentAmount;
    }
    public String getPaymentStatus() {
        return paymentStatus;
    }
    public LocalDateTime getInitiatedAt() {
        return initiatedAt;
    }
    public LocalDateTime getCompletedAt() {
        return completedAt;
    }
    public void setClaim(Claims claim) {
        this.claim = claim;
    }
    public void setBeneficiaryType(String beneficiaryType) {
        BeneficiaryType = beneficiaryType;
    }
    public void setBeneficiaryAccountNumber(String beneficiaryAccountNumber) {
        BeneficiaryAccountNumber = beneficiaryAccountNumber;
    }
    public void setPaymentAmount(Long paymentAmount) {
        this.paymentAmount = paymentAmount;
    }
    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }
    @PrePersist
    public void prePersist() {
        this.initiatedAt = LocalDateTime.now();
    }
    @PreUpdate
    public void preUpdate() {
        if ("COMPLETED".equalsIgnoreCase(this.paymentStatus))
        {
            this.completedAt = LocalDateTime.now();
        }
    }

}
