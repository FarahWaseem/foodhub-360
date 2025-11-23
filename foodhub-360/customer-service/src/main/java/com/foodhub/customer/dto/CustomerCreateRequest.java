package com.foodhub.customer.dto;

import com.foodhub.customer.validation.ValidEmail;
import com.foodhub.customer.validation.ValidPassword;
import com.foodhub.customer.validation.ValidPhone;
import lombok.*;
import jakarta.validation.constraints.*;
import java.util.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CustomerCreateRequest {
    @NotBlank(message = "Name is required")
    @Size(min = 2, max = 100, message = "Name must be between 2 and 100 characters")
    private String name;

    @ValidEmail(message = "Invalid email format")
    @NotBlank(message = "Email is required")
    private String email;

    @ValidPhone(message = "Invalid phone number format")
    @NotBlank(message = "Phone is required")
    private String phone;

    @ValidPassword(message = "Password does not meet security requirements")
    @NotBlank(message = "Password is required")
    private String password;

    @Builder.Default
    private List<AddressRequest> addresses = new ArrayList<>();
}