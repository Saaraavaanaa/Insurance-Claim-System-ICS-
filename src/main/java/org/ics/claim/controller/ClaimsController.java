package org.ics.claim.controller;

import org.ics.async.ClaimWorkflowProcessor;
import org.ics.claim.dto.request.ClaimRequest;
import org.ics.claim.dto.response.ClaimResponse;
import org.ics.claim.service.ClaimsService;
import org.ics.dto.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/ics/v1")
public class ClaimsController
{
    private final ClaimsService claimsService;
    private final ClaimWorkflowProcessor claimWorkflowProcessor;


    public ClaimsController(ClaimsService claimsService, ClaimWorkflowProcessor claimWorkflowProcessor) {
        this.claimsService = claimsService;
        this.claimWorkflowProcessor = claimWorkflowProcessor;
    }

    @PostMapping(path = "/claims", consumes = "application/json")
    @PreAuthorize("hasRole('CX')")
    public ResponseEntity<ApiResponse<ClaimResponse>> createClaim(@RequestBody ClaimRequest request)
    {
        ClaimResponse response = claimsService.createClaim(request);
        claimWorkflowProcessor.processClaim(response.claimId());
        return ResponseEntity.status(201).body(new ApiResponse<>(org.ics.common.Status.SUCCESS, "Claim Created Successfully", response));
    }
    @GetMapping("/claims/{claimId:\\d+}")
    @PreAuthorize("hasAnyRole('CX','ADMIN')")
    public ResponseEntity<ApiResponse<ClaimResponse>> getClaimById(@PathVariable Long claimId)
    {
        ClaimResponse response = claimsService.getClaimById(claimId);
        return ResponseEntity.ok(new ApiResponse<>(org.ics.common.Status.SUCCESS, "Claim Fetched Successfully", response));
     }
}
