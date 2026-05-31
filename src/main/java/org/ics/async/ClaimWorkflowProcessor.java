package org.ics.async;

import org.ics.claim.entity.Claims;
import org.ics.claim.enums.ClaimStatus;
import org.ics.claim.repository.claimRepository.ClaimsRepository;
import org.ics.document.service.DocumentVerificationService;
import org.ics.fraud.service.FraudDetectionService;
import org.ics.notification.service.KafkaProducerService;
import org.ics.payment.service.PaymentService;
import org.ics.policy.service.PolicyValidationService;
import org.ics.workflow.service.WorkflowService;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class ClaimWorkflowProcessor
{
    private final ClaimsRepository claimsRepository;
    private final WorkflowService workflowService;
    private final PolicyValidationService policyService;
    private final DocumentVerificationService documentService;
    private final FraudDetectionService fraudService;
    private final PaymentService paymentService;
    private final KafkaProducerService kafkaProducerService;

    public ClaimWorkflowProcessor(ClaimsRepository claimsRepository, WorkflowService workflowService, PolicyValidationService policyService, DocumentVerificationService documentService, FraudDetectionService fraudService, PaymentService paymentService, KafkaProducerService kafkaProducerService) {
        this.claimsRepository = claimsRepository;
        this.workflowService = workflowService;
        this.policyService = policyService;
        this.documentService = documentService;
        this.fraudService = fraudService;
        this.paymentService = paymentService;
        this.kafkaProducerService = kafkaProducerService;
    }

    @Async("workflowExecutor")
    public void processClaim(Long claimId) {

        while (true) {

            Claims claim = claimsRepository.findById(claimId)
                    .orElseThrow(() -> new RuntimeException("Claim not found"));

            ClaimStatus status = claim.getCurrentStatus();

            switch (status) {

                case CREATED:
                    workflowService.updateWorkflow(claim,
                            ClaimStatus.POLICY_VALIDATION_PENDING.toString(),
                            "Policy Validation In Progress", "System");
                    policyService.validatePolicy(claimId);
                    break;

                case POLICY_VALIDATED:
                    workflowService.updateWorkflow(claim,
                            ClaimStatus.DOCUMENT_VERIFICATION_PENDING.toString(),
                            "Document Verification Pending", "System");
                    documentService.verifyDocuments(claimId);
                    break;

                case DOCUMENT_VERIFIED:
                    workflowService.updateWorkflow(claim,
                            ClaimStatus.FRAUD_CHECK_PENDING.toString(),
                            "Fraud Check Pending", "System");
                    fraudService.performFraudCheck(claimId);
                    break;

                case FRAUD_CHECK_PASSED:
                    workflowService.updateWorkflow(claim,
                            ClaimStatus.PAYMENT_PROCESSING_PENDING.toString(),
                            "Payment Processing Pending", "System");
                    paymentService.processPayment(claimId);
                    break;

                default:
                    break;
            }

            Claims updated = claimsRepository.findById(claimId).orElseThrow();

            if (updated.getCurrentStatus() == status ||
                    updated.getCurrentStatus() == ClaimStatus.COMPLETED ||
                    updated.getCurrentStatus() == ClaimStatus.REJECTED) {
                break;
            }
        }

        Claims finalClaim = claimsRepository.findById(claimId).orElseThrow();

        if (finalClaim.getCurrentStatus() == ClaimStatus.REJECTED) {
            kafkaProducerService.sendNotification("REJECTED: Claim ID " + claimId);
        }

        if (finalClaim.getCurrentStatus() == ClaimStatus.COMPLETED) {
            kafkaProducerService.sendNotification("COMPLETED: Claim ID " + claimId);
        }
    }
}
