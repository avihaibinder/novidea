package com.example.NovideaProject;

import com.example.NovideaProject.model.Claim;
import com.example.NovideaProject.model.ClaimStatus;
import com.example.NovideaProject.model.Policy;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import com.example.NovideaProject.repo.ClaimRepository;
import com.example.NovideaProject.repo.PolicyRepository;

import java.time.LocalDate;

@SpringBootApplication
public class NovideaProjectApplication {

    public static void main(String[] args) {
        SpringApplication.run(NovideaProjectApplication.class, args);
    }

    @Bean
    public CommandLineRunner fakeData(PolicyRepository policyRepository, ClaimRepository claimRepository) {
        return args -> {
            Policy policy1 = new Policy();
            policy1.setId("Policy1");
            policy1.setExpirationDate(LocalDate.now().plusDays(10));
            policy1.setPremium(1000);
            policyRepository.save(policy1);

            Policy policy2 = new Policy();
            policy2.setId("Policy2");
            policy2.setExpirationDate(LocalDate.now().plusDays(30));
            policy2.setPremium(2000);
            policyRepository.save(policy2);

            Policy policy3 = new Policy();
            policy3.setId("Policy3");
            policy3.setExpirationDate(LocalDate.now().plusDays(60));
            policy3.setPremium(1500);
            policyRepository.save(policy3);

            Claim claim1 = new Claim();
            claim1.setPolicy(policy1);
            claim1.setAmount(450); // 450 / 1000 = 0.45 -> APPROVED
            claim1.setStatus(ClaimStatus.APPROVED);
            claimRepository.save(claim1);

            Claim claim2 = new Claim();
            claim2.setPolicy(policy2);
            claim2.setAmount(1400); // 1400 / 2000 = 0.70 -> PENDING
            claim2.setStatus(ClaimStatus.PENDING);
            claimRepository.save(claim2);

            Claim claim3 = new Claim();
            claim3.setPolicy(policy3);
            claim3.setAmount(1400); // 1400 / 1500 = 0.933 -> REJECTED
            claim3.setStatus(ClaimStatus.REJECTED);
            claimRepository.save(claim3);
        };
    }
}
