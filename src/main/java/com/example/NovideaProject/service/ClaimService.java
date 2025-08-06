package com.example.NovideaProject.service;

import com.example.NovideaProject.model.Claim;
import com.example.NovideaProject.model.Policy;
import com.example.NovideaProject.repo.ClaimRepository;
import com.example.NovideaProject.repo.PolicyRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class ClaimService {
    private final ClaimRepository claimRepository;
    private final PolicyRepository policyRepository;

    public ClaimService(ClaimRepository claimRepository, PolicyRepository policyRepository) {
        this.claimRepository = claimRepository;
        this.policyRepository = policyRepository;
    }

    public ResponseEntity<Claim> createNewClaim(Claim claim, String policyId) {
        Policy policy = policyRepository.findById(policyId)
                .orElseThrow(() -> new IllegalArgumentException("policyId= " + policyId));
        claim.setPolicy(policy);
        claim.updateStatus(policy.getPremium());
        Claim newClaim = claimRepository.saveAndFlush(claim);
        return new ResponseEntity<>(newClaim, HttpStatus.CREATED);
    }

    public ResponseEntity<List<Claim>> getAllClaims() {
        List<Claim> claims = claimRepository.findAll();
        return new ResponseEntity<>(claims, HttpStatus.OK);
    }

    public ResponseEntity<List<Claim>> getByPolicyId(String policyId) {
        Policy policy = policyRepository.findById(policyId)
                .orElseThrow(() -> new IllegalArgumentException("policyId" + policyId));
        List<Claim> policies = claimRepository.findByPolicy(policy);
        return new ResponseEntity<>(policies, HttpStatus.OK);
    }

    public ResponseEntity<Claim> updateClaim(Claim claim) {
        claim = findClaimIfExists(claim.getId());
        claim.updateStatus();
        claim = claimRepository.saveAndFlush(claim);
        return new ResponseEntity<>(claim, HttpStatus.OK);
    }

    public ResponseEntity<Policy> deleteClaim(String id) {
        Claim claim = findClaimIfExists(id);
        claimRepository.delete(claim);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    private Claim findClaimIfExists(String id) {
        return claimRepository.findById(id).orElseThrow(() -> new NoSuchElementException("id=" + id));
    }
}
