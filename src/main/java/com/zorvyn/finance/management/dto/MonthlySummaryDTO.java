package com.zorvyn.finance.management.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Schema(description = "Monthly financial summary")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class MonthlySummaryDTO {

    @Schema(description = "Month number (1 = January, 12 = December)", example = "4")
    private Integer month;

    @Schema(description = "Total income for the month", example = "20000")
    private Double income;

    @Schema(description = "Total expense for the month", example = "15000")
    private Double expense;
}