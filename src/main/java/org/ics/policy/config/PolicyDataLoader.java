package org.ics.policy.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.ics.policy.dto.request.PolicyRequest;
import org.ics.policy.service.PolicyService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.io.InputStream;
import java.util.List;

@Component
@Order(3)
public class PolicyDataLoader implements CommandLineRunner {
    private final PolicyService policyService;
    private final ObjectMapper objectMapper;

    public PolicyDataLoader(PolicyService policyService, ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
        this.policyService = policyService;
    }


    @Override
    public void run(String... args) throws Exception {
            InputStream inputStream = getClass()
                    .getResourceAsStream("/policies.json");
        List<PolicyRequest> policies = objectMapper.readValue(inputStream,
                objectMapper.getTypeFactory()
                        .constructCollectionType(List.class, PolicyRequest.class));
        for (PolicyRequest policy : policies) {
            policyService.createPolicy(policy);
        }
        System.out.println("Loaded " + policies.size() + " policies from JSON file.");
    }
}
