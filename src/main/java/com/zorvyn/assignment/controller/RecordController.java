package com.zorvyn.assignment.controller;

import com.zorvyn.assignment.dto.ApiResponse;
import com.zorvyn.assignment.dto.RecordRequestDTO;
import com.zorvyn.assignment.dto.RecordResponseDTO;
import com.zorvyn.assignment.entity.FinancialRecord;
import com.zorvyn.assignment.enums.RecordType;
import com.zorvyn.assignment.service.RecordCreationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(
        name = "Record Management" ,
        description = "Api endpoint to manage the record and performing the CRUD"
)
@RestController
@RequestMapping("/api/records")
@RequiredArgsConstructor
public class RecordController {

    private final RecordCreationService service;

    @Operation(
            summary = "Create new Record",
            description = "User with Role_ADMIN can create new Record"
    )
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<ApiResponse<RecordResponseDTO>> creation(@Valid @RequestBody RecordRequestDTO requestDTO){
        RecordResponseDTO save = service.save(requestDTO);
        ApiResponse<RecordResponseDTO> apiResponse = ApiResponse.<RecordResponseDTO>builder()
                .status(HttpStatus.CREATED.value())
                .message("Record created Successfully")
                .data(save)
                .build();
        return new ResponseEntity<>(apiResponse, HttpStatus.CREATED);
    }

    @Operation(
            summary = "Fetch all the Records",
            description = "User with ROLE_ADMIN , ROLE_ANALYST can can access this endpoint"
    )
    @PreAuthorize("hasAnyRole('ADMIN', 'ANALYST')")
    @GetMapping
    public ResponseEntity<ApiResponse<Page<RecordResponseDTO>>> getAll(Pageable pageable){
        Page<RecordResponseDTO> all = service.getAll(pageable);
        ApiResponse<Page<RecordResponseDTO>> fetched = ApiResponse.<Page<RecordResponseDTO>>builder()
                .status(HttpStatus.OK.value())
                .message("Record Fetched Successfully")
                .data(all)
                .build();
        return ResponseEntity.ok(fetched);
    }

    @Operation(
            summary = "Fetch Record by id",
            description = "User with ROLE_ADMIN , ROLE_ANALYST can can access this endpoint"
    )
    @PreAuthorize("hasAnyRole('ADMIN', 'ANALYST')")
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<RecordResponseDTO>> getByID(@PathVariable Long id){
        RecordResponseDTO byId = service.getById(id);
        ApiResponse<RecordResponseDTO> build = ApiResponse.<RecordResponseDTO>builder()
                .status(HttpStatus.OK.value())
                .message("Record Fetched Successfully for " + id)
                .data(byId)
                .build();
        return ResponseEntity.ok(build);
    }

    @Operation(
            summary = "Update Record",
            description = "User with Role_ADMIN can update Record"
    )
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<RecordResponseDTO>> update(@PathVariable Long id,
                                                    @Valid
                                                    @RequestBody RecordRequestDTO requestDTO){
        RecordResponseDTO update = service.update(id, requestDTO);
        ApiResponse<RecordResponseDTO> apiResponse = ApiResponse.<RecordResponseDTO>builder()
                .status(HttpStatus.OK.value())
                .message("Record Updated Successfully for " + id)
                .data(update)
                .build();

        return new ResponseEntity<>(apiResponse,HttpStatus.OK);
    }

    @Operation(
            summary = "Delete Record",
            description = "User with Role_ADMIN can delete Record"
    )
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteRecord(@PathVariable Long id){
        service.delete(id);
        ApiResponse<Void> response = ApiResponse.<Void>builder()
                .status(HttpStatus.NO_CONTENT.value())
                .message("Record Deleted Successfully for " + id)
                .data(null)
                .build();
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(response);
    }

    @Operation(
            summary = "Get dashboard summary types",
            description = "Returns aggregated financial insights including total income, expenses, and net balance.It can take record type , category , start and end date ,User with any role can access this endpoint"
    )
    @GetMapping("/filter")
    @PreAuthorize("hasAnyRole('ADMIN' , 'ANALYST', 'VIEWER')")
    public ResponseEntity<ApiResponse<List<RecordResponseDTO>>> getFilteredRecords(
            @RequestParam(required = false) RecordType type,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String startDate,
            @RequestParam(required = false) String endDate
    ) {

        List<RecordResponseDTO> records = service.getFilteredRecords(type, category, startDate, endDate);

        ApiResponse<List<RecordResponseDTO>> response = ApiResponse.<List<RecordResponseDTO>>builder()
                .status(HttpStatus.OK.value())
                .message("Filtered records fetched successfully")
                .data(records)
                .build();

        return ResponseEntity.ok(response);
    }

}
