package org.ics.payment.service;

import org.ics.claim.entity.Claims;
import org.ics.claim.enums.ClaimStatus;
import org.ics.claim.repository.claimRepository.ClaimsRepository;
import org.ics.claim.service.ClaimsService;
import org.ics.payment.entity.Payments;
import org.ics.payment.repository.PaymentsRepository;
import org.ics.policy.entity.Policies;
import org.ics.policy.repository.policyRepository.PolicyRepository;
import org.ics.workflow.service.WorkflowService;
import org.springframework.stereotype.Service;

@Service
public class PaymentService
{
    private final PaymentsRepository paymentsRepository;
    private final ClaimsRepository claimsRepository;
    private final WorkflowService workflowService;
    private final ClaimsService claimsService;
    private final PolicyRepository policyRepository;

    public PaymentService(PaymentsRepository paymentsRepository, ClaimsRepository claimsRepository, WorkflowService workflowService, ClaimsService claimsService, PolicyRepository policyRepository) {
        this.paymentsRepository = paymentsRepository;
        this.claimsRepository = claimsRepository;
        this.workflowService = workflowService;
        this.claimsService = claimsService;
        this.policyRepository = policyRepository;
    }
    public void processPayment(Long ClaimId)
    {
        Claims claim = claimsRepository.findById(ClaimId).orElseThrow(() -> new RuntimeException("Claim not found"));
        Long requestedAmount = claim.getRequestedAmount();
        String status = ClaimStatus.APPROVED.toString();
        workflowService.updateWorkflow(claim, status, "Payment Processing Started", "System");

        Payments payment = new Payments();
        workflowService.updateWorkflow(claim, ClaimStatus.PAYMENT_PROCESSING_PENDING.toString(), "Payment Processing Started", "System");
        payment.setClaim(claim);
        payment.setPaymentAmount(requestedAmount);
        payment.setPaymentStatus("COMPLETED");
        paymentsRepository.save(payment);

        workflowService.updateWorkflow(claim, ClaimStatus.COMPLETED.toString(), "Payment Completed", "System");
        claim.setApprovedAmount(requestedAmount);
        claimsRepository.save(claim);
        Policies policy = claim.getPolicies();
        requestedAmount = policy.getUsedCoverageAmount() + requestedAmount;
        policy.setUsedCoverageAmount(requestedAmount);
        policyRepository.save(policy);
        claimsService.updateClaimStatus(claim, ClaimStatus.COMPLETED.toString(), "System", "Payment completed successfully.");
    }
}
