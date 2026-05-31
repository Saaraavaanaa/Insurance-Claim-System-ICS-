package org.ics.notification.entity;

import jakarta.persistence.*;
import org.ics.claim.entity.Claims;

import java.time.LocalDateTime;

@Entity
public class Notification
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long notificationId;
    @ManyToOne
    @JoinColumn(name = "claim_id")
    Claims claim;
    String message;
    String deliveryStatus;
    LocalDateTime sentAt;

    public Notification() {
    }

    public Notification(Claims claim, String message, String deliveryStatus, LocalDateTime sentAt) {
        this.claim = claim;
        this.message = message;
        this.deliveryStatus = deliveryStatus;
        this.sentAt = sentAt;
    }

    public Long getNotificationId() {
        return notificationId;
    }

    public Claims getClaim() {
        return claim;
    }

    public String getMessage() {
        return message;
    }

    public String getDeliveryStatus() {
        return deliveryStatus;
    }

    public LocalDateTime getSentAt() {
        return sentAt;
    }

    public void setClaim(Claims claim) {
        this.claim = claim;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setDeliveryStatus(String deliveryStatus) {
        this.deliveryStatus = deliveryStatus;
    }

    @PrePersist
    public void prePersist() {
        if (sentAt == null) {
            sentAt = LocalDateTime.now();
        }
    }



}
