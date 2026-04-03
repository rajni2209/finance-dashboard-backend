package com.zorvyn.finance.management.service;

import com.zorvyn.finance.management.dto.CategorySummaryDTO;
import com.zorvyn.finance.management.dto.DashboardResponseDTO;
import com.zorvyn.finance.management.dto.MonthlySummaryDTO;
import com.zorvyn.finance.management.dto.RecordResponseDTO;
import com.zorvyn.finance.management.enums.RecordType;
import com.zorvyn.finance.management.repository.FinancialRecordRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class FinancialRecordImpl implements FinancialRecordService {

    private final FinancialRecordRepository financialRecordRepository;

    @Override
    public DashboardResponseDTO getDashboard() {
        Double income = Optional.ofNullable(financialRecordRepository.getTotalByType(RecordType.INCOME)).orElse(0.0) ;
        Double expense = Optional.ofNullable(financialRecordRepository.getTotalByType(RecordType.EXPENSE)).orElse(0.0) ;

//        Category
        List<CategorySummaryDTO> categorySummary = financialRecordRepository.getCategorySummary()
                .stream()
                .map(objects -> CategorySummaryDTO.builder()
                        .category((String) objects[0])
                        .income((Double) objects[1])
                        .expense((Double) objects[2])
                        .build())
                .toList();

        List<MonthlySummaryDTO> monthlySummary = financialRecordRepository.getMonthlyIncomeExpense()
                .stream()
                .map(objects -> MonthlySummaryDTO.builder()
                        .month((Integer) objects[0])
                        .income((Double) objects[1])
                        .expense((Double) objects[2])
                        .build())
                .toList();

        List<RecordResponseDTO> recent = financialRecordRepository.findTop5ByOrderByDateDesc()
                .stream()
                .map(r -> RecordResponseDTO.builder()
                        .amount(r.getAmount())
                        .type(r.getType())
                        .category(r.getCategory())
                        .description(r.getDescription())
                        .date(r.getDate())
                        .build())
                .toList();

        return DashboardResponseDTO.builder()
                .totalIncome(income)
                .totalExpense(expense)
                .netBalance(income-expense)
                .categorySummary(categorySummary)
                .monthlySummary(monthlySummary)
                .recentTransactions(recent)
                .build();

    }


}
