package org.ics.claim.repository.claimHistoryRepository;

import org.ics.claim.entity.ClaimHistory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClaimHistoryRepository extends JpaRepository<ClaimHistory, Long>
{

}
