package com.example.NovideaProject.controller;

import com.example.NovideaProject.model.Claim;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.NovideaProject.service.ClaimService;

import java.util.List;

@RestController
@RequestMapping("/claims")
public class ClaimController {

    private final ClaimService claimService;

    public ClaimController(ClaimService claimService) {
        this.claimService = claimService;
    }

    @PostMapping("/{policyId}")
    public ResponseEntity<Claim> createNewClaim(@RequestBody Claim claim, @PathVariable String policyId) {
        return claimService.createNewClaim(claim, policyId);
    }

    @GetMapping
    public ResponseEntity<List<Claim>> getAllClaims() {
        return claimService.getAllClaims();
    }

    @GetMapping("/policy/{policyId}")
    public ResponseEntity<List<Claim>> getByPolicyId(@PathVariable String policyId) {
        return claimService.getByPolicyId(policyId);
    }

    @PutMapping
    public ResponseEntity<Claim> updateClaim(@RequestBody Claim claim) {
        return claimService.updateClaim(claim);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        claimService.deleteClaim(id);
    }
}