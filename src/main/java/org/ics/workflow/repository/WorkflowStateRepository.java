package org.ics.workflow.repository;

import org.ics.claim.entity.Claims;
import org.ics.workflow.entity.WorkflowState;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface WorkflowStateRepository extends JpaRepository<WorkflowState, Long>
{
    WorkflowState findByClaim(Claims claim);
    List<WorkflowState> findByCurrentState(String currentState);
}
