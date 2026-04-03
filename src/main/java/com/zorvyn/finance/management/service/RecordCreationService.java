package com.zorvyn.finance.management.service;

import com.zorvyn.finance.management.dto.RecordRequestDTO;
import com.zorvyn.finance.management.dto.RecordResponseDTO;
import com.zorvyn.finance.management.enums.RecordType;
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
