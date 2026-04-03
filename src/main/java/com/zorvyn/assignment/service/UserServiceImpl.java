package com.zorvyn.assignment.service;

import com.zorvyn.assignment.dto.UpdateRoleRequest;
import com.zorvyn.assignment.dto.UpdateStatusRequest;
import com.zorvyn.assignment.dto.UserResponseDTO;
import com.zorvyn.assignment.entity.User;
import com.zorvyn.assignment.exception.ResourceNotFoundException;
import com.zorvyn.assignment.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService{

    private final UserRepository userRepository;

    @Override
    public List<UserResponseDTO> allUser() {
        return userRepository.findAll()
                .stream()
                .map(this::mapper)
                .toList();
    }

    @Override
    public UserResponseDTO updateRole(Long id, UpdateRoleRequest request) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("user not found"));

        user.setRole(request.getRole());

        return mapper(userRepository.save(user));

    }

    @Override
    public UserResponseDTO updateStatus(Long id, UpdateStatusRequest request) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("user not found"));

        user.setActive(request.isActive());

        return mapper(userRepository.save(user));
    }

    public UserResponseDTO mapper(User user){
        return UserResponseDTO.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .role(user.getRole())
                .active(user.isActive())
                .build();
    }
}
