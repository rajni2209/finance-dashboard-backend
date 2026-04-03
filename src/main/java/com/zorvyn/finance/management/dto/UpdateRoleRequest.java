package com.zorvyn.finance.management.dto;

import com.zorvyn.finance.management.enums.Role;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "Request DTO for updating user role")
@Data
public class UpdateRoleRequest {

    @Schema(description = "New role to assign (VIEWER, ANALYST, ADMIN)", example = "ADMIN")
    private Role role;
}