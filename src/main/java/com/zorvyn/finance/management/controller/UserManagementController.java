package com.zorvyn.finance.management.controller;

import com.zorvyn.finance.management.dto.UpdateRoleRequest;
import com.zorvyn.finance.management.dto.UpdateStatusRequest;
import com.zorvyn.finance.management.dto.UserResponseDTO;
import com.zorvyn.finance.management.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(
        name = "User Management",
        description = "Api endpoint for managing the user and their role by admin only"
)
@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class UserManagementController {

    private final UserService userService;

    @Operation(
            summary = "Fetch User",
            description = "Get all the details about the each user it includes their role , active or not active status etc.."
    )
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public ResponseEntity<List<UserResponseDTO>> getAllUsers(){
        List<UserResponseDTO> userResponseDTOS = userService.allUser();
        return ResponseEntity.ok(userResponseDTOS);
    }

    @Operation(
            summary = "Role Updation Admin Only",
            description = "Admin can assign the role of the user eg.. VIEWER , ANALYST"
    )
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}/role")
    public ResponseEntity<UserResponseDTO> updateRole(
            @PathVariable Long id,
            @RequestBody UpdateRoleRequest request
            ){

        UserResponseDTO userResponseDTO = userService.updateRole(id, request);
        return ResponseEntity.ok(userResponseDTO);
    }

    @Operation(
            summary = "Status Updation Admin Only",
            description = "Admin Update the user status eg.. active = true , active = false"
    )
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}/status")
    public ResponseEntity<UserResponseDTO> updateStatus(
            @PathVariable Long id,
            @RequestBody UpdateStatusRequest request
            ){

        return ResponseEntity.ok(userService.updateStatus(id, request));
    }

}
