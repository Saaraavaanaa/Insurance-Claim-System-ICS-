package org.ics.policy.repository.policyRepository;

import org.ics.auth.entity.User;
import org.ics.policy.entity.Policies;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PolicyRepository extends JpaRepository<Policies, Long>
{
    Optional<Policies> findByPolicyNumber(String policyNumber);
    List<Policies> findByUser(User user);
}
