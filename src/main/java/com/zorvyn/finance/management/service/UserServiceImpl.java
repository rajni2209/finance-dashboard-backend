package com.zorvyn.finance.management.service;

import com.zorvyn.finance.management.dto.UpdateRoleRequest;
import com.zorvyn.finance.management.dto.UpdateStatusRequest;
import com.zorvyn.finance.management.dto.UserResponseDTO;
import com.zorvyn.finance.management.entity.User;
import com.zorvyn.finance.management.exception.ResourceNotFoundException;
import com.zorvyn.finance.management.repository.UserRepository;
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
