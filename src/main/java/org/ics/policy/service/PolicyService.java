package org.ics.policy.service;

import org.ics.auth.entity.User;
import org.ics.auth.repository.userRepository.UserRepository;
import org.ics.policy.dto.PolicyMemberDto;
import org.ics.policy.dto.request.PolicyRequest;
import org.ics.policy.dto.response.GetPoliciesResponse;
import org.ics.policy.dto.response.PolicyResponse;
import org.ics.policy.entity.Policies;
import org.ics.policy.entity.PolicyCoverage;
import org.ics.policy.entity.PolicyMember;
import org.ics.policy.entity.PremiumPayments;
import org.ics.policy.repository.policyCoverageRepository.PolicyCoverageRepository;
import org.ics.policy.repository.policyMemberRepository.PolicyMemberRepository;
import org.ics.policy.repository.policyRepository.PolicyRepository;
import org.ics.policy.repository.premiumPaymentsRepository.PremiumPaymentsRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class PolicyService
{
    private final PolicyRepository policyRepository;
    private final PolicyMemberRepository policyMemberRepository;
    private final PremiumPaymentsRepository premiumPaymentsRepository;
    private final PolicyCoverageRepository policyCoverageRepository;
    private final UserRepository userRepository;

    public PolicyService(PolicyRepository policyRepository, PolicyMemberRepository policyMemberRepository, PremiumPaymentsRepository premiumPaymentsRepository, PolicyCoverageRepository policyCoverageRepository, UserRepository userRepository)
    {
        this.policyRepository = policyRepository;
        this.policyMemberRepository = policyMemberRepository;
        this.premiumPaymentsRepository = premiumPaymentsRepository;
        this.policyCoverageRepository = policyCoverageRepository;
        this.userRepository = userRepository;
    }
    @Transactional
    public PolicyResponse createPolicy(PolicyRequest request)
    {
        Policies policy = new Policies();
        policy.setPolicyType(request.policyType());
        policy.setCoverageAmount(request.coverageAmount());
        policy.setStartDate(request.startDate());
        policy.setEndDate(request.endDate());
        policy.setPremiumAmount(
                request.premiumPayments().premiumAmount()
        );
        policy.setCurrentStatus("ACTIVE");
        policy.setStatus("ACTIVE");
        policy.setUsedCoverageAmount(0L);

        String email = request.userEmail();

        User user = userRepository.findByEmail(email.trim())
                .orElseThrow(() ->
                        new RuntimeException(
                                "User not found with email : " + email
                        ));

        policy.setUser(user);

        // SAVE POLICY
        Policies savedPolicy = policyRepository.save(policy);

        // GENERATE POLICY NUMBER
        String policyNumber = "POL" + String.format("%06d", savedPolicy.getId());

        savedPolicy.setPolicyNumber(policyNumber);

        policyRepository.save(savedPolicy);

        // SAVE COVERAGES
        policyCoverageRepository.saveAll(request.policyCoverage().stream().map(coverage -> {
                            PolicyCoverage policyCoverage =
                                    new PolicyCoverage();

                            policyCoverage.setPolicy(savedPolicy);

                            policyCoverage.setCoverageType(
                                    coverage.coverageType());

                            policyCoverage.setWaitingPeriodDays(
                                    coverage.waitingPeriodDays());

                            policyCoverage.setCoverageLimit(
                                    coverage.coverageAmount());

                            return policyCoverage;

                        }).toList()
        );

        // SAVE MEMBERS
        List<PolicyMember> savedMembers =
        policyMemberRepository.saveAll(
                request.policyMembers()
                        .stream()
                        .map(member -> {

                            PolicyMember policyMember =
                                    new PolicyMember();

                            policyMember.setPolicy(savedPolicy);

                            policyMember.setAge(member.age());

                            policyMember.setMemberName(
                                    member.name());

                            policyMember.setRelationship(
                                    member.relationship());

                            policyMember.setGender(
                                    member.gender());

                            return policyMember;

                        }).toList()
        );

        // SAVE PAYMENT
        PremiumPayments premiumPayments =
                new PremiumPayments();

        premiumPayments.setPolicy(savedPolicy);

        premiumPayments.setPaymentDate(
                LocalDateTime.now());

        premiumPayments.setPaymentStatus("PAID");

        premiumPayments.setAmount(
                request.premiumPayments().premiumAmount());

        premiumPayments.setTransactionReference(
                request.premiumPayments()
                        .transactionReference());

        premiumPaymentsRepository.save(
                premiumPayments
        );

        return new PolicyResponse(
                savedPolicy.getPolicyNumber(),
                savedPolicy.getPolicyType(),
                savedPolicy.getCoverageAmount(),
                savedPolicy.getStartDate(),
                savedPolicy.getEndDate(),
                savedPolicy.getPremiumAmount(),
                savedMembers.stream()
                        .map(member -> new PolicyMemberDto(
                                member.getMemberName(),
                                member.getRelationship(),
                                member.getAge(),
                                member.getGender()
                        ))
                        .toList()
        );
    }

    public List<GetPoliciesResponse> getPolicies()
    {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        //getRoles
        String email = authentication.getName();
        boolean isAdmin = authentication.getAuthorities()
                .stream()
                .anyMatch(a -> a.getAuthority().equals("ADMIN"));
        if(isAdmin){
            List<Policies> policies = policyRepository.findAll();
            return policies.stream()
                    .map(policy -> new GetPoliciesResponse(
                            policy.getPolicyNumber(),
                            policy.getPolicyType(),
                            policy.getCoverageAmount(),
                            policy.getStartDate(),
                            policy.getEndDate(),
                            policy.getPremiumAmount()
                    ))
                    .toList();
        }
        else{
            User user = userRepository.findByEmail(email)
                    .orElseThrow(() -> new RuntimeException("User not found with email: " + email));
            List<Policies> policies = policyRepository.findByUser(user);

            return policies.stream()
                    .map(policy -> new GetPoliciesResponse(
                            policy.getPolicyNumber(),
                            policy.getPolicyType(),
                            policy.getCoverageAmount(),
                            policy.getStartDate(),
                            policy.getEndDate(),
                            policy.getPremiumAmount()
                    ))
                    .toList();

        }

    }


}
