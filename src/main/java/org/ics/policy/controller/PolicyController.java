package org.ics.policy.controller;

import org.ics.common.Status;
import org.ics.dto.ApiResponse;
import org.ics.policy.dto.request.PolicyRequest;
import org.ics.policy.dto.response.GetPoliciesResponse;
import org.ics.policy.dto.response.PolicyResponse;
import org.ics.policy.service.PolicyService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ics/v1")
public class PolicyController
{
    private final PolicyService policyService;

    public PolicyController(PolicyService policyService) {
        this.policyService = policyService;
    }

    @PostMapping(path = "/policies", consumes = "application/json")
    @PreAuthorize("hasAnyRole('ADMIN', 'CX')")
    public ResponseEntity<ApiResponse<PolicyResponse>> createPolicy(@RequestBody PolicyRequest request)
    {
        PolicyResponse response = policyService.createPolicy(request);
        return ResponseEntity.status(201).body(new ApiResponse<>(Status.SUCCESS, "Policy Created Successfully", response));
    }
    @GetMapping(path="/policies")
    @PreAuthorize("hasAnyRole('ADMIN', 'CX')")
    public ResponseEntity<ApiResponse<List<GetPoliciesResponse>>> getPolicyByNumber()
    {       List<GetPoliciesResponse> response = policyService.getPolicies();
        return ResponseEntity.status(200).body(new ApiResponse<>(Status.SUCCESS, "Policy Fetched Successfully", response));
    }
}
