package org.ics.claim.service;

import jakarta.transaction.Transactional;
import org.ics.async.ClaimWorkflowProcessor;
import org.ics.auth.entity.User;
import org.ics.auth.repository.userRepository.UserRepository;
import org.ics.claim.dto.request.ClaimRequest;
import org.ics.claim.dto.response.ClaimResponse;
import org.ics.claim.entity.ClaimHistory;
import org.ics.claim.entity.Claims;
import org.ics.claim.enums.ClaimStatus;
import org.ics.claim.repository.claimHistoryRepository.ClaimHistoryRepository;
import org.ics.claim.repository.claimRepository.ClaimsRepository;
import org.ics.policy.entity.Policies;
import org.ics.policy.repository.policyRepository.PolicyRepository;
import org.ics.workflow.service.WorkflowService;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class ClaimsService
{
    private final ClaimsRepository claimsRepository;
    private final UserRepository userRepository;
    private final PolicyRepository policyRepository;
    private final ClaimHistoryRepository claimHistoryRepository;

    private final WorkflowService workflowService;

    public ClaimsService(ClaimsRepository claimsRepository, UserRepository userRepository, PolicyRepository policyRepository, ClaimHistoryRepository claimHistoryRepository, WorkflowService workflowService) {
        this.claimsRepository = claimsRepository;
        this.userRepository = userRepository;
        this.policyRepository = policyRepository;
        this.claimHistoryRepository = claimHistoryRepository;
        this.workflowService = workflowService;
    }
    @Transactional
    public ClaimResponse createClaim(ClaimRequest request)
    {
        User user = new User();
        Policies policy = new Policies();
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        user = userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found with email: " + email));
        policy = policyRepository.findByPolicyNumber(request.policyNumber()).orElseThrow(() -> new RuntimeException("Policy not found with number: " + request.policyNumber()));
        Claims claim = new Claims();
        claim.setRequestedAmount(request.requestedAmount());
        claim.setHospitalName(request.hospitalName());
        claim.setClaimType(request.claimType());
        claim.setDischargeDate(request.dischargeDate());
        claim.setAdmissionDate(request.admissionDate());
        claim.setPolicies(policy);
        claim.setUsers(user);

        Claims savedClaim = claimsRepository.save(claim);
        String claimNumber =
                "CLA" + String.format("%06d",
                        savedClaim.getId());

        savedClaim.setClaimNumber(claimNumber);
        savedClaim = claimsRepository.save(savedClaim);
        updateClaimStatus(savedClaim, ClaimStatus.CREATED.toString(), "System", "");

        workflowService.updateWorkflow(savedClaim, "CREATED", "Claim Created", "System");

        return new ClaimResponse(savedClaim.getId(),savedClaim.getClaimNumber(),savedClaim.getCurrentStatus());

    }
    public Claims updateClaimStatus(Claims claims, String status , String changedBy, String remarks)
    {
        Claims existingClaim = claimsRepository.findById(claims.getId()).orElseThrow(() -> new RuntimeException("Claim not found with id: " + claims.getId()));
        String oldStatus = null;
        if(existingClaim.getCurrentStatus() != null)
        {
            oldStatus = existingClaim.getCurrentStatus().toString();
            ClaimStatus newStatus = ClaimStatus.valueOf(status);
            existingClaim.setCurrentStatus(newStatus);
        }
        else{
            existingClaim.setCurrentStatus(ClaimStatus.valueOf(status));
        }
        Claims updatedClaim = claimsRepository.save(existingClaim);
        ClaimHistory history = new ClaimHistory();
        history.setClaim(updatedClaim);
        history.setOldStatus(oldStatus);
        history.setNewStatus(status);
        history.setChangedBy(changedBy);
        history.setRemarks(remarks);
        claimHistoryRepository.save(history);
        return updatedClaim;

    }
    public ClaimResponse getClaimById(Long id)
    {
        Claims claim = claimsRepository.findById(id).orElseThrow(() -> new RuntimeException("Claim not found with id: " + id));
        return new ClaimResponse(claim.getId(), claim.getClaimNumber(), claim.getCurrentStatus());
    }
}
