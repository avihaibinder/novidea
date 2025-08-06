package com.example.NovideaProject.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;

@Entity
@Data
@Getter
public class Claim {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @ManyToOne
    @JoinColumn(name = "policy_id", nullable = false)
    private Policy policy;

    private int amount;

    @Enumerated(EnumType.STRING)
    private ClaimStatus status;

    public void updateStatus() {
        updateStatus(policy.getPremium());
    }

    public void updateStatus(int premium) {
        double ratio = (double) getAmount() / premium;
        if (ratio <= 0.5) {
            setStatus(ClaimStatus.APPROVED);
        } else if (ratio <= 0.75) {
            setStatus(ClaimStatus.PENDING);
        } else {
            setStatus(ClaimStatus.REJECTED);
        }
    }
}