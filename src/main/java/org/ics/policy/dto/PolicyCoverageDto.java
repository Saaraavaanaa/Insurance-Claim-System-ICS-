package org.ics.policy.dto;

public record PolicyCoverageDto(
        String coverageType,
        Long coverageAmount,
        int waitingPeriodDays
) {
}
