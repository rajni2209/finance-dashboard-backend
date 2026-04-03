package com.zorvyn.finance.management.dto;

import com.zorvyn.finance.management.enums.Role;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Schema(description = "DTO representing user details")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserResponseDTO {

    @Schema(description = "User ID", example = "101")
    private Long id;

    @Schema(description = "Full name", example = "Rajnikant Kumar")
    private String name;

    @Schema(description = "Email address", example = "rajni@example.com")
    private String email;

    @Schema(description = "User role", example = "ADMIN")
    private Role role;

    @Schema(description = "User account active status", example = "true")
    private boolean active;
}
