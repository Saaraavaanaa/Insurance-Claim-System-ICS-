package org.ics.workflow.repository;

import org.ics.workflow.entity.WorkflowAudit;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WorkflowAuditRepository extends JpaRepository<WorkflowAudit, Long>{

}
