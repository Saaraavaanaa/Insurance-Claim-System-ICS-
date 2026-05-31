package org.ics.policy.dto.request;

import org.ics.policy.dto.PolicyCoverageDto;
import org.ics.policy.dto.PolicyMemberDto;
import org.ics.policy.dto.PremiumPaymentDto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public record PolicyRequest(
        String policyType,
        Long coverageAmount,
        LocalDate startDate,
        LocalDate endDate,

        List<PolicyCoverageDto> policyCoverage,
        List<PolicyMemberDto> policyMembers,
        PremiumPaymentDto premiumPayments,
        String userEmail
) {

}
