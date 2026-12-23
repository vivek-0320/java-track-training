package com.example.spring_rest.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Entity
public class Policy {
    @Id
    @Positive(message = "Policy ID must be greater than zero")
    private int id;

    @NotBlank(message = "Customer name is required")
    private String customerName;

    @NotBlank(message = "Policy type is required")
    private String policyType;

    @Positive(message = "Premium amount must be greater than zero")
    private double premiumAmount;
}
