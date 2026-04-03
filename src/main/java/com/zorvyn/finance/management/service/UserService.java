package com.zorvyn.finance.management.service;

import com.zorvyn.finance.management.dto.UpdateRoleRequest;
import com.zorvyn.finance.management.dto.UpdateStatusRequest;
import com.zorvyn.finance.management.dto.UserResponseDTO;

import java.util.List;

public interface UserService {

    List<UserResponseDTO> allUser();

    UserResponseDTO updateRole(Long id, UpdateRoleRequest request);

    UserResponseDTO updateStatus(Long id, UpdateStatusRequest request);

}
