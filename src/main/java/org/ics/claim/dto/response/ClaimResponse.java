package org.ics.claim.dto.response;

import org.ics.claim.enums.ClaimStatus;

public record ClaimResponse(
        Long claimId,
        String claimNumber,
        ClaimStatus status
){
}
