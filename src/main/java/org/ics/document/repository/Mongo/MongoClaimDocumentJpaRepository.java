package org.ics.document.repository.Mongo;

import org.ics.document.entity.ClaimDocument;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface MongoClaimDocumentJpaRepository
        extends MongoRepository<ClaimDocument, Long> {
    List<ClaimDocument> findByClaimId(Long claimId);
    Boolean existsByClaimId(Long claimId);
}
