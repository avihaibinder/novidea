package com.example.NovideaProject.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.Getter;

import java.time.LocalDate;

@Entity
@Data
@Getter
public class Policy {
    @Id
    private String id;

    private LocalDate expirationDate;

    private int premium;
}