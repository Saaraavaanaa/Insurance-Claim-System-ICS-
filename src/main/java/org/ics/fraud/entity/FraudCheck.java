package org.ics.fraud.entity;

import jakarta.persistence.*;
import org.ics.claim.entity.Claims;

import java.time.LocalDateTime;

@Entity
@Table(name = "fraud_check")
public class FraudCheck
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "claim_id")
    private Claims claims;
    private String status;
    private String remarks;
    private LocalDateTime checkedAt;

    public FraudCheck() {
    }

    public FraudCheck(Claims claims, String status, String remarks) {
        this.claims = claims;
        this.status = status;
        this.remarks = remarks;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Claims getClaims() {
        return claims;
    }

    public void setClaims(Claims claims) {
        this.claims = claims;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public LocalDateTime getCheckedAt() {
        return checkedAt;
    }

    @PrePersist
    public void prePersist() {
        this.checkedAt = LocalDateTime.now();
    }

}
