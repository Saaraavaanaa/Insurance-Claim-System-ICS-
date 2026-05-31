package org.ics.policy.service;

import org.ics.async.ClaimWorkflowProcessor;
import org.ics.claim.entity.Claims;
import org.ics.claim.enums.ClaimStatus;
import org.ics.claim.repository.claimRepository.ClaimsRepository;
import org.ics.claim.service.ClaimsService;
import org.ics.policy.entity.Policies;
import org.ics.workflow.service.WorkflowService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;

@Service
public class PolicyValidationService
{
    private final ClaimsService claimsService;
    private final ClaimsRepository claimsRepository;
    private final WorkflowService workflowService;

    public PolicyValidationService(ClaimsService claimsService, ClaimsRepository claimsRepository, WorkflowService workflowService) {
        this.claimsService = claimsService;
        this.claimsRepository = claimsRepository;
        this.workflowService = workflowService;
    }
    public void validatePolicy(Long claimId)
    {
        String status = ClaimStatus.POLICY_VALIDATION_IN_PROGRESS.toString();
        Claims claim = claimsRepository.findById(claimId).orElseThrow(() -> new RuntimeException("Claim not found"));
        workflowService.updateWorkflow(claim, status , "Policy Validation In Progress", "System");

        LocalDate admissionDate = claim.getAdmissionDate();
        LocalDate dischargeDate = claim.getDischargeDate();
        Policies policy = claim.getPolicies();
        status = ClaimStatus.REJECTED.toString();
        Long availableCoverage =
                policy.getCoverageAmount() - (policy.getUsedCoverageAmount());

        if(admissionDate.isAfter(dischargeDate))
        {

            workflowService.updateWorkflow(claim, status,"Policy Validation Failed: " + "Admission date cannot be after discharge date.", "System");
            claimsService.updateClaimStatus(claim, status ,"System", "Admission date cannot be after discharge date.");

        }
        else if (admissionDate.isBefore(policy.getStartDate()) || dischargeDate.isAfter(policy.getEndDate()))
        {

            workflowService.updateWorkflow(claim, status,"Policy Validation Failed: " + "Claim dates are outside the policy coverage period.", "System");
            claimsService.updateClaimStatus(claim, status ,"System", "Claim dates are outside the policy coverage period.");
        }
        else if(claim.getRequestedAmount().compareTo(policy.getCoverageAmount()) < 0 && claim.getRequestedAmount() > availableCoverage)
        {
            workflowService.updateWorkflow(claim, status,"Policy Validation Failed: " + "Requested amount exceeds policy coverage", "System");
            claimsService.updateClaimStatus(claim, status ,"System", "Requested amount exceeds policy coverage");
        }
        else{
            status = ClaimStatus.POLICY_VALIDATED.toString();
            workflowService.updateWorkflow(claim, status,"Policy Validation Failed: " + "Policy validation successful.", "System");
            claimsService.updateClaimStatus(claim, status ,"System", "Policy validation successful.");
        }
    }
}
