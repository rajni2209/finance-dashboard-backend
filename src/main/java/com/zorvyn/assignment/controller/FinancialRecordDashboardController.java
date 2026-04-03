package com.zorvyn.assignment.controller;

import com.zorvyn.assignment.dto.DashboardResponseDTO;
import com.zorvyn.assignment.service.FinancialRecordService;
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
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
public class FinancialRecordDashboardController {

    private final FinancialRecordService recordService;

    @Operation(
            summary = "Get dashboard summary",
            description = "Returns aggregated financial insights including total income, expenses, and net balance ,User with any role can access this endpoint"
    )
    @PreAuthorize("hasAnyRole('ADMIN' , 'ANALYST', 'VIEWER')")
    @GetMapping
    public ResponseEntity<DashboardResponseDTO> dashResponse(){
        DashboardResponseDTO dashboard = recordService.getDashboard();
        return ResponseEntity.ok(dashboard);
    }

}
