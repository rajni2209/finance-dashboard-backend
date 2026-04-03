package com.zorvyn.finance.management.dto;

import com.zorvyn.finance.management.enums.RecordType;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Schema(description = "DTO for creating a financial record")
@Data
@Builder
public class RecordRequestDTO {

    @NotNull
    @Positive
    @Schema(description = "Transaction amount", example = "1500.50", required = true)
    private Double amount;

    @NotNull
    @Schema(description = "Type of transaction (INCOME or EXPENSE)", example = "INCOME", required = true)
    private RecordType type;

    @NotBlank
    @Schema(description = "Transaction category", example = "Food", required = true)
    private String category;

    @NotNull
    @Schema(description = "Transaction date", example = "2026-04-03", required = true)
    private LocalDate date;

    @NotBlank
    @Schema(description = "Transaction description", example = "Dinner at restaurant", required = true)
    private String description;

    @NotNull
    @Schema(description = "User ID associated with the record", example = "101", required = true)
    private Long userId;
}
