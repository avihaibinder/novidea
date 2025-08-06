package com.example.NovideaProject.service;

import com.example.NovideaProject.model.Policy;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import com.example.NovideaProject.repo.PolicyRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.NoSuchElementException;

@Service
public class PolicyService {
    private final PolicyRepository policyRepository;

    public PolicyService(PolicyRepository policyRepository) {
        this.policyRepository = policyRepository;
    }

    public ResponseEntity<Policy> createNewPolicy(Policy policy) {
        Policy newPolicy = policyRepository.saveAndFlush(policy);
        return new ResponseEntity<>(newPolicy, HttpStatus.CREATED);
    }

    public ResponseEntity<Policy> getPolicyById(String id) {
        Policy policy = findPolicyIfExists(id);
        return new ResponseEntity<>(policy, HttpStatus.OK);
    }

    public ResponseEntity<Policy> updatePolicy(Policy policy) {
        findPolicyIfExists(policy.getId());
        policy = policyRepository.saveAndFlush(policy);
        return new ResponseEntity<>(policy, HttpStatus.OK);
    }

    public ResponseEntity<Policy> deletePolicy(String id) {
        Policy policy = findPolicyIfExists(id);
        policyRepository.delete(policy);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    public ResponseEntity<List<Policy>> getExpiringInDays(int days) {
        LocalDate today = LocalDate.now();
        LocalDate maxDate = today.plusDays(days);
        List<Policy> policies = policyRepository.findByExpirationDateBefore(maxDate);
        return new ResponseEntity<>(policies, HttpStatus.OK);
    }

    private Policy findPolicyIfExists(String id) {
        return policyRepository.findById(id).orElseThrow(() -> new NoSuchElementException("policyId=" + id));
    }
}
