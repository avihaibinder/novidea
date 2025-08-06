package com.example.NovideaProject.repo;

import com.example.NovideaProject.model.Claim;
import com.example.NovideaProject.model.Policy;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ClaimRepository extends JpaRepository<Claim, String> {
    List<Claim> findByPolicy(Policy policy);
}