package com.zorvyn.assignment.service;

import com.zorvyn.assignment.dto.RecordRequestDTO;
import com.zorvyn.assignment.dto.RecordResponseDTO;
import com.zorvyn.assignment.entity.FinancialRecord;
import com.zorvyn.assignment.enums.RecordType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface RecordCreationService {

    RecordResponseDTO save(RecordRequestDTO recordRequestDTO);
    RecordResponseDTO getById(Long id);
    Page<RecordResponseDTO> getAll(Pageable pageable);
    RecordResponseDTO update(Long id, RecordRequestDTO recordRequestDTO);
    void delete(Long id);
    List<RecordResponseDTO> getFilteredRecords(
            RecordType type,
            String category,
            String startDate,
            String endDate
    );
}
