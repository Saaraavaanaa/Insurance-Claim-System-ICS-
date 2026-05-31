package org.ics.fraud.service;

import org.ics.claim.entity.Claims;
import org.ics.claim.enums.ClaimStatus;
import org.ics.claim.repository.claimRepository.ClaimsRepository;
import org.ics.claim.service.ClaimsService;
import org.ics.fraud.entity.FraudCheck;
import org.ics.fraud.repository.FraudRepository;
import org.ics.workflow.service.WorkflowService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FraudDetectionService
{
    private final FraudRepository fraudRepository;
    private final ClaimsRepository claimsRepository;
    private final WorkflowService workflowService;
    private final ClaimsService claimsService;

    public FraudDetectionService(FraudRepository fraudRepository, ClaimsRepository claimsRepository, WorkflowService workflowService, ClaimsService claimsService) {
        this.fraudRepository = fraudRepository;
        this.claimsRepository = claimsRepository;
        this.workflowService = workflowService;
        this.claimsService = claimsService;
    }

    public void performFraudCheck(Long claimId)
    {
        Claims claim = claimsRepository.findById(claimId).orElseThrow(() -> new RuntimeException("Claim not found"));
        String status = ClaimStatus.FRAUD_CHECK_IN_PROGRESS.toString();
        workflowService.updateWorkflow(claim, status,"Fraud Check Started", "System");

        List<Claims> duplicateClaims = claimsRepository.findDupicalteClaims(claim);
        System.out.println(
                "Thread : "
                        + Thread.currentThread().getName()+
                "Claim " + claim.getId() +
                        " status before fraud check = " +
                        claim.getCurrentStatus()
        );
        if (!duplicateClaims.isEmpty())
        {
            boolean olderClaimExists =
                    duplicateClaims.stream()
                            .anyMatch(c ->
                                    c.getCreatedAt()
                                            .isBefore(claim.getCreatedAt()));
            if(olderClaimExists)
            {
                reject(claim);

            }
            else{
                pass(claim);
            }
        }
        else{
            pass(claim);
        }


    }
    public void pass(Claims claim){
        FraudCheck fraudCheck = new FraudCheck();
        fraudCheck.setClaims(claim);
        fraudCheck.setRemarks("No duplicate claims found");
        fraudCheck.setStatus("CLEAR");
        fraudRepository.save(fraudCheck);
        workflowService.updateWorkflow(claim, ClaimStatus.FRAUD_CHECK_PASSED.toString(), "Fraud Check Passed", "System");
        claimsService.updateClaimStatus(claim, String.valueOf(ClaimStatus.FRAUD_CHECK_PASSED), "System", "No fraud detected, claim passed fraud check");
    }
    public void reject(Claims claim){
        FraudCheck fraudCheck = new FraudCheck();
        fraudCheck.setClaims(claim);
        fraudCheck.setRemarks("Potential duplicate claim detected");
        fraudCheck.setStatus("FLAGGED");
        fraudRepository.save(fraudCheck);
        workflowService.updateWorkflow(claim, ClaimStatus.REJECTED.toString(), "Fraud Check Failed", "System");
        claimsService.updateClaimStatus(claim, String.valueOf(ClaimStatus.REJECTED), "System", "Claim flagged for potential fraud due to duplicate claims");
    }

}
