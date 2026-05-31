package org.ics.policy.dto.response;

import java.time.LocalDate;

public record GetPoliciesResponse(
    String policyNumber,
    String policyType,
    Long coverageAmount,
    LocalDate startDate,
    LocalDate endDate,
    Long premiumAmount

)
{}
