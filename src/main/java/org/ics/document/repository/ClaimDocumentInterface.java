package org.ics.document.repository;

import org.ics.document.entity.ClaimDocument;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ClaimDocumentInterface
{
    List<ClaimDocument> findByClaimId(Long claimId);
    ClaimDocument save(ClaimDocument claimDocument);
    List<ClaimDocument> findAll();
    Boolean existsByClaimId(Long claimId);

}
