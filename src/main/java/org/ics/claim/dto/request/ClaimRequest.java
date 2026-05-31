package org.ics.claim.dto.request;

import java.time.LocalDate;

public record ClaimRequest(
        String policyNumber,
        String hospitalName,
        String claimType,
        Long requestedAmount,
        LocalDate admissionDate,
        LocalDate dischargeDate
)
{
}
