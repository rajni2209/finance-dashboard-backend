package com.zorvyn.finance.management.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "Request DTO for updating user status")
@Data
public class UpdateStatusRequest {

    @Schema(description = "User active status", example = "true")
    private boolean active;
}