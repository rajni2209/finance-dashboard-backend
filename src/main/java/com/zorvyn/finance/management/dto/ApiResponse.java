package com.zorvyn.finance.management.dto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

@Schema(description = "Generic API response wrapper")
@Builder
@Data
public class ApiResponse<T> {

    @Schema(description = "HTTP status code", example = "200")
    private int status;

    @Schema(description = "Response message", example = "Request successful")
    private String message;

    @Schema(description = "Actual response data")
    private T data;
}