package com.zorvyn.finance.management.security;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Schema(description = "User registration request DTO")
@Getter
@Setter
public class RegisterRequest {

    @NotBlank
    @Schema(description = "Full name of the user", example = "Rajnikant Kumar", required = true)
    private String name;

    @Email
    @NotBlank
    @Schema(description = "Email address", example = "rajni@example.com", required = true)
    private String email;

    @NotBlank
    @Size(min = 8 ,message = "password length must be 8-15")
    @Schema(description = "User password", example = "password123", required = true)
    private String password;
}