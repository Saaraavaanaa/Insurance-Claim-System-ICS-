package org.ics.claim.repository.claimRepository;

import org.ics.claim.entity.Claims;
import org.ics.policy.entity.Policies;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ClaimsRepository extends JpaRepository<Claims, Long>, ClaimsRepositoryCustom
{
}
