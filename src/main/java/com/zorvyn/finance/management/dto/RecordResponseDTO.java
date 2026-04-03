package com.zorvyn.finance.management.dto;

import com.zorvyn.finance.management.enums.RecordType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDate;

@Schema(description = "DTO representing a financial record")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RecordResponseDTO {

    @Schema(description = "Transaction amount", example = "1500.50")
    private Double amount;

    @Schema(description = "Transaction type", example = "INCOME")
    private RecordType type;

    @Schema(description = "Transaction category", example = "Food")
    private String category;

    @Schema(description = "Transaction description", example = "Dinner")
    private String description;

    @Schema(description = "Transaction date", example = "2026-04-03")
    private LocalDate date;
}