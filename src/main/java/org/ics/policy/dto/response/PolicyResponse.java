package org.ics.policy.dto.response;

import org.ics.policy.dto.PolicyCoverageDto;
import org.ics.policy.dto.PolicyMemberDto;
import org.ics.policy.dto.PremiumPaymentDto;

import java.time.LocalDate;
import java.util.List;

public record PolicyResponse(
        String policyNumber,
        String policyType,
        Long coverageAmount,
        LocalDate startDate,
        LocalDate endDate,
        Long premiumAmount,
        List<PolicyMemberDto> policyMembers
)
{

}
