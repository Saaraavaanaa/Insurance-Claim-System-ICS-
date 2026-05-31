package org.ics.payment.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "payment_transactions")
public class PaymentTransactions {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long transactionId;
    @ManyToOne
    @JoinColumn(name = "payment_id")
    private Payments payment;
    private String externalTransactionReference;
    private String transactionStatus;
    private int retryCount;
    private String failureReason;
    private LocalDateTime transactionTimestamp;

    public PaymentTransactions() {
    }

    public PaymentTransactions(Payments payment, String externalTransactionReference, String transactionStatus, int retryCount, String failureReason) {
        this.payment = payment;
        this.externalTransactionReference = externalTransactionReference;
        this.transactionStatus = transactionStatus;
        this.retryCount = retryCount;
        this.failureReason = failureReason;
    }

    public Long getTransactionId() {
        return transactionId;
    }
    public Payments getPayment() {
        return payment;
    }
    public String getExternalTransactionReference() {
        return externalTransactionReference;
    }
    public String getTransactionStatus() {
        return transactionStatus;
    }
    public int getRetryCount() {
        return retryCount;
    }
    public String getFailureReason() {
        return failureReason;
    }
    public LocalDateTime getTransactionTimestamp() {
        return transactionTimestamp;
    }
    public void setPayment(Payments payment) {
        this.payment = payment;
    }
    public void setExternalTransactionReference(String externalTransactionReference) {
        this.externalTransactionReference = externalTransactionReference;
    }
    public void setTransactionStatus(String transactionStatus) {
        this.transactionStatus = transactionStatus;
    }
    public void setRetryCount(int retryCount) {
        this.retryCount = retryCount;
    }
    public void setFailureReason(String failureReason) {
        this.failureReason = failureReason;
    }
    @PrePersist
    public void prePersist() {
        this.transactionTimestamp = LocalDateTime.now();
    }
}
