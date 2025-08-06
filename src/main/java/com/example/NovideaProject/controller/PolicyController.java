package com.example.NovideaProject.controller;

import com.example.NovideaProject.model.Policy;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.NovideaProject.service.PolicyService;

import java.util.List;

@RestController
@RequestMapping("/policies")
public class PolicyController {
    private final PolicyService policyService;

    public PolicyController(PolicyService policyService) {
        this.policyService = policyService;
    }

    @PostMapping
    public ResponseEntity<Policy> createNewPolicy(@RequestBody Policy policy) {
        return policyService.createNewPolicy(policy);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Policy> getPolicyById(@PathVariable String id) {
        return policyService.getPolicyById(id);
    }

    @PutMapping
    public ResponseEntity<Policy> updatePolicy(@RequestBody Policy policy) {
        return policyService.updatePolicy(policy);
    }

    @DeleteMapping("/{id}")
    public void deletePolicy(@PathVariable String id) {
        policyService.deletePolicy(id);
    }

    @GetMapping("/expiring/{days}")
    public ResponseEntity<List<Policy>> getExpiringInDays(@PathVariable int days) {
        return policyService.getExpiringInDays(days);
    }
}
