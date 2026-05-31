package org.ics.claim.repository.claimRepository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.ics.claim.entity.Claims;
import org.ics.claim.enums.ClaimStatus;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ClaimsRepositoryImpl implements ClaimsRepositoryCustom{
    @PersistenceContext
    private final EntityManager entityManager;

    public ClaimsRepositoryImpl(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    @Override
    public List<Claims> findDupicalteClaims(Claims claims)
    {
        String jpql = """
    SELECT c
    FROM Claims c
    WHERE c.policies = :policy
      AND c.admissionDate = :admissionDate
      AND c.dischargeDate = :dischargeDate
      AND c.currentStatus <> :rejectedStatus
      AND c.currentStatus <> :completedStatus
      AND c.id <> :claimId
    """;

        TypedQuery<Claims> query =
                entityManager.createQuery(jpql, Claims.class);

        query.setParameter("policy", claims.getPolicies());
        query.setParameter("admissionDate", claims.getAdmissionDate());
        query.setParameter("dischargeDate", claims.getDischargeDate());
        query.setParameter("rejectedStatus", ClaimStatus.REJECTED);
        query.setParameter("completedStatus", ClaimStatus.COMPLETED);
        query.setParameter("claimId", claims.getId());

        return query.getResultList();
    }
}
