package org.ics.fraud.repository;

import org.ics.fraud.entity.FraudCheck;
import org.ics.fraud.service.FraudDetectionService;
import org.ics.policy.entity.Policies;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FraudRepository extends JpaRepository<FraudCheck , Long>
{
}
