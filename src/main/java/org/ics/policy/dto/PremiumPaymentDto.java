package org.ics.policy.dto;

public record PremiumPaymentDto(
        Long premiumAmount,
        String transactionReference

) {
}
