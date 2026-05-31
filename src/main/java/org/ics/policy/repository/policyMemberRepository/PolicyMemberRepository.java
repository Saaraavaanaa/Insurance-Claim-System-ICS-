package org.ics.policy.repository.policyMemberRepository;

import org.ics.policy.entity.PolicyMember;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PolicyMemberRepository extends JpaRepository<PolicyMember, Long>
{
}
