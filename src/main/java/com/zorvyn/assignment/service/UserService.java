package com.zorvyn.assignment.service;

import com.zorvyn.assignment.dto.UpdateRoleRequest;
import com.zorvyn.assignment.dto.UpdateStatusRequest;
import com.zorvyn.assignment.dto.UserResponseDTO;

import java.util.List;

public interface UserService {

    List<UserResponseDTO> allUser();

    UserResponseDTO updateRole(Long id, UpdateRoleRequest request);

    UserResponseDTO updateStatus(Long id, UpdateStatusRequest request);

}
