package org.ics.policy.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "premium_payments")
public class PremiumPayments {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long premiumPaymentId;
    @ManyToOne
    @JoinColumn(name = "policy_id")
    private Policies policy;
    private Long amount;
    private String paymentStatus;
    private String transactionReference;
    private LocalDateTime paymentDate;

    public PremiumPayments() {
    }

    public PremiumPayments(Policies policy, Long amount, String paymentStatus, String transactionReference, LocalDateTime paymentDate) {
        this.policy = policy;
        this.amount = amount;
        this.paymentStatus = paymentStatus;
        this.transactionReference = transactionReference;
        this.paymentDate = paymentDate;
    }

    public Long getPremiumPaymentId() {
        return premiumPaymentId;
    }

    public void setPremiumPaymentId(Long premiumPaymentId) {
        this.premiumPaymentId = premiumPaymentId;
    }

    public Policies getPolicy() {
        return policy;
    }

    public void setPolicy(Policies policy) {
        this.policy = policy;
    }

    public Long getAmount() {
        return amount;
    }

    public void setAmount(Long amount) {
        this.amount = amount;
    }
    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public String getTransactionReference() {
        return transactionReference;
    }

    public void setTransactionReference(String transactionReference) {
        this.transactionReference = transactionReference;
    }

    public LocalDateTime getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(LocalDateTime paymentDate) {
        this.paymentDate = paymentDate;
    }
    public LocalDateTime getCreatedAt() {
        return paymentDate;
    }
}
