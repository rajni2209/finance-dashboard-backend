package com.zorvyn.finance.management.security;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Schema(description = "Login request DTO")
@Data
public class AuthRequest {

    @NotBlank
    @Email
    @Schema(description = "User email", example = "rajni@example.com", required = true)
    private String email;

    @NotBlank
    @Size(min = 8 , max = 15 , message = "password length must be 8-15")
    @Schema(description = "User password", example = "password123", required = true)
    private String password;
}
