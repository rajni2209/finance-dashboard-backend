package com.zorvyn.finance.management.controller;

import com.zorvyn.finance.management.dto.DashboardResponseDTO;
import com.zorvyn.finance.management.service.FinancialRecordService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;



@Tag(name = "Financial Record" , description = "APIs for managing income and expense records")
@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class FinancialRecordDashboardController {

    private final FinancialRecordService recordService;

    @Operation(
            summary = "Get dashboard summary",
            description = "Returns aggregated financial insights including total income, expenses, and net balance ,User with any role can access this endpoint"
    )
    @PreAuthorize("hasAnyRole('ADMIN' , 'ANALYST', 'VIEWER')")
    @GetMapping("/dashboard")
    public ResponseEntity<DashboardResponseDTO> dashResponse(){
        DashboardResponseDTO dashboard = recordService.getDashboard();
        return ResponseEntity.ok(dashboard);
    }

//    @Operation(
//            summary = "Get dashboard summary types",
//            description = "Returns aggregated financial insights including total income, expenses, and net balance.It can take record type , category , start and end date ,User with any role can access this endpoint"
//    )
//    @PreAuthorize("hasAnyRole('ADMIN' , 'ANALYST', 'VIEWER')")
//    @GetMapping("/records")
//    public ResponseEntity<List<FinancialRecord>> getFilteredRecords(
//            @RequestParam(required = false) RecordType type,
//            @RequestParam(required = false) String category,
//            @RequestParam(required = false) String startDate,
//            @RequestParam(required = false) String endDate
//    ) {
//        return ResponseEntity.ok(
//                recordService.getFilteredRecords(type, category, startDate, endDate)
//        );
//    }
}
