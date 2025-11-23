package com.foodhub.customer.dto;

import com.foodhub.customer.validation.ValidEmail;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AuthRequest {
    @NotBlank(message = "Email is required")
    @ValidEmail(message = "Email must be valid")
    private String email;

    @NotBlank(message = "Password is required")
    private String password;
}

