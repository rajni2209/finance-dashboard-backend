package com.zorvyn.finance.management.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Schema(description = "Category-wise financial summary")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CategorySummaryDTO {

    @Schema(description = "Category name", example = "Food")
    private String category;

    @Schema(description = "Total income in this category", example = "10000")
    private Double income;

    @Schema(description = "Total expense in this category", example = "5000")
    private Double expense;
}