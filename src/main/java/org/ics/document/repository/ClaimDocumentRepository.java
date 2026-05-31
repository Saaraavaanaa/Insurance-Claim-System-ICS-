package org.ics.document.repository;

import org.ics.document.entity.ClaimDocument;
import org.ics.document.repository.Mongo.MongoClaimDocumentJpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ClaimDocumentRepository implements ClaimDocumentInterface {

    private final MongoClaimDocumentJpaRepository mongoRepo;

    public ClaimDocumentRepository(MongoClaimDocumentJpaRepository mongoRepo) {
        this.mongoRepo = mongoRepo;
    }


    @Override
    public List<ClaimDocument> findByClaimId(Long claimId) {
        return mongoRepo.findByClaimId(claimId);
    }

    @Override
    public ClaimDocument save(ClaimDocument claimDocument) {
        return mongoRepo.save(claimDocument);
    }

    @Override
    public List<ClaimDocument> findAll()
    {
        return mongoRepo.findAll();
    }

    @Override
    public Boolean existsByClaimId(Long claimId) {
        return mongoRepo.existsByClaimId(claimId);
    }
}
