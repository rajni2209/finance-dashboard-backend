package com.zorvyn.assignment.service;

import com.zorvyn.assignment.dto.DashboardResponseDTO;
import com.zorvyn.assignment.dto.RecordRequestDTO;
import com.zorvyn.assignment.dto.RecordResponseDTO;
import com.zorvyn.assignment.entity.FinancialRecord;
import com.zorvyn.assignment.enums.RecordType;

import java.util.List;

public interface FinancialRecordService {

    DashboardResponseDTO getDashboard();
}
