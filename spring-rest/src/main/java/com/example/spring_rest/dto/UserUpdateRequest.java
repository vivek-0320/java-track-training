package com.example.spring_rest.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record UserUpdateRequest(
        @Positive(message = "User ID must be greater than zero")
        int id,
        @Email(message = "Email must be valid")
        @Pattern(regexp = ".*\\S.*", message = "Email must not be blank")
        String email,
        @Size(min = 5, max = 50, message = "Name must be between 5 and 50 characters")
        @Pattern(regexp = ".*\\S.*", message = "Name must not be blank")
        String name,
        @Size(min = 8, max = 100, message = "Password must be between 8 and 100 characters")
        @Pattern(regexp = ".*\\S.*", message = "Password must not be blank")
        String password
) {
}
