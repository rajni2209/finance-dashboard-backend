package com.zorvyn.assignment.service;

import com.zorvyn.assignment.dto.CategorySummaryDTO;
import com.zorvyn.assignment.dto.DashboardResponseDTO;
import com.zorvyn.assignment.dto.MonthlySummaryDTO;
import com.zorvyn.assignment.dto.RecordResponseDTO;
import com.zorvyn.assignment.enums.RecordType;
import com.zorvyn.assignment.repository.FinancialRecordRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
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
