package org.ics.claim.repository.claimRepository;

import org.ics.claim.entity.Claims;
import org.ics.policy.entity.Policies;

import java.util.List;

public interface ClaimsRepositoryCustom {
    List<Claims> findDupicalteClaims(Claims claim);
}
