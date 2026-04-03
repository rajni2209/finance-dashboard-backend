package com.zorvyn.finance.management.service;

import com.zorvyn.finance.management.dto.RecordRequestDTO;
import com.zorvyn.finance.management.dto.RecordResponseDTO;
import com.zorvyn.finance.management.entity.FinancialRecord;
import com.zorvyn.finance.management.entity.User;
import com.zorvyn.finance.management.enums.RecordType;
import com.zorvyn.finance.management.exception.ResourceNotFoundException;
import com.zorvyn.finance.management.repository.FinancialRecordRepository;
import com.zorvyn.finance.management.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RecordCreationImpl implements RecordCreationService{

    private final FinancialRecordRepository recordRepository;
    private final UserRepository userRepository;


    @Override
    public RecordResponseDTO save(RecordRequestDTO recordRequestDTO) {

        User user = userRepository.findById(recordRequestDTO.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("user not found"));

        FinancialRecord financialRecord = FinancialRecord.builder()
                .amount(recordRequestDTO.getAmount())
                .type(recordRequestDTO.getType())
                .category(recordRequestDTO.getCategory())
                .date(recordRequestDTO.getDate())
                .description(recordRequestDTO.getDescription())
                .user(user)
                .build();
        FinancialRecord save = recordRepository.save(financialRecord);
        return mapper(save);

    }

    @Override
    public RecordResponseDTO getById(Long id) {
        FinancialRecord financialRecord = recordRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("record not found"));
        return mapper(financialRecord);
    }

    @Override
    public Page<RecordResponseDTO> getAll(Pageable pageable) {
        return recordRepository.findAll(pageable)
                .map(this::mapper);
    }

    @Override
    public RecordResponseDTO update(Long id, RecordRequestDTO recordRequestDTO) {

        FinancialRecord financialRecord = recordRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("record not found"));

        User user = userRepository.findById(recordRequestDTO.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("user not found"));

        financialRecord.setAmount(recordRequestDTO.getAmount());
        financialRecord.setType(recordRequestDTO.getType());
        financialRecord.setCategory(recordRequestDTO.getCategory());
        financialRecord.setDate(recordRequestDTO.getDate());
        financialRecord.setDescription(recordRequestDTO.getDescription());
        financialRecord.setUser(user);

        FinancialRecord updated = recordRepository.save(financialRecord);
        return mapper(updated);
    }

    @Override
    public void delete(Long id) {
        FinancialRecord financialRecord = recordRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("record not found"));

        recordRepository.delete(financialRecord);
    }

    public List<RecordResponseDTO> getFilteredRecords(
            RecordType type,
            String category,
            String startDate,
            String endDate
    ) {

        LocalDate start = (startDate != null) ? LocalDate.parse(startDate) : null;
        LocalDate end = (endDate != null) ? LocalDate.parse(endDate) : null;

        List<FinancialRecord> records =
                recordRepository.findWithFilters(type, category, start, end);

        return records.stream()
                .map(this::mapper)
                .toList();
    }

    private RecordResponseDTO mapper(FinancialRecord record){
        return RecordResponseDTO.builder()
                .amount(record.getAmount())
                .type(record.getType())
                .category(record.getCategory())
                .date(record.getDate())
                .description(record.getDescription())
                .build();
    }

}
