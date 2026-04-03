package com.zorvyn.finance.management.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.util.List;

@Schema(description = "Dashboard summary response containing financial insights")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DashboardResponseDTO {

    @Schema(description = "Total income across all records", example = "50000")
    private Double totalIncome;

    @Schema(description = "Total expenses across all records", example = "30000")
    private Double totalExpense;

    @Schema(description = "Net balance (income - expenses)", example = "20000")
    private Double netBalance;

    @Schema(description = "Category-wise financial breakdown")
    private List<CategorySummaryDTO> categorySummary;

    @Schema(description = "Monthly financial trends")
    private List<MonthlySummaryDTO> monthlySummary;

    @Schema(description = "Recent financial transactions")
    private List<RecordResponseDTO> recentTransactions;
}