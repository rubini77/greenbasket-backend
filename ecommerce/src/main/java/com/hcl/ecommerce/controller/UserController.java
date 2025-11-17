package com.hcl.ecommerce.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hcl.ecommerce.payload.UserRequestDTO;
import com.hcl.ecommerce.payload.UserResponseDTO;
import com.hcl.ecommerce.service.UserService;

/**
 * REST controller for user-related endpoints.
 * <p>
 * Handles updating, retrieving, listing, and deleting users for both admin and user roles.
 */
@RestController
@RequestMapping("/api")
public class UserController {

    @Autowired
    private UserService userService;

    /**
     * Updates a user by their ID.
     *
     * @param id the user ID
     * @param userRequest the user request payload
     * @return the updated user response DTO
     */
    @PreAuthorize("hasRole('USER')")
    @PutMapping("/public/update-user/{id}")
    public ResponseEntity<UserResponseDTO> updateUser(@PathVariable Long id,
                                                      @RequestBody UserRequestDTO userRequest) {
        UserResponseDTO updatedUser = userService.updateUser(id, userRequest);
        return new ResponseEntity<UserResponseDTO>(updatedUser, HttpStatus.OK);
    }

    /**
     * Retrieves a user by their ID.
     *
     * @param id the user ID
     * @return the user response DTO
     */
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    @GetMapping("/public/get-user/{id}")
    public ResponseEntity<UserResponseDTO> getUserById(@PathVariable Long id) {
        UserResponseDTO userResponse = userService.getUserById(id);
        return new ResponseEntity<UserResponseDTO>(userResponse, HttpStatus.OK);
    }

    /**
     * Retrieves all users (admin only).
     *
     * @return a list of user response DTOs
     */
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/admin/get-all-users")
    public ResponseEntity<List<UserResponseDTO>> getAllUsers() {
        List<UserResponseDTO> users = userService.getAllUsers();
        return new ResponseEntity<List<UserResponseDTO>>(users, HttpStatus.OK);
    }

    /**
     * Deletes a user by their ID.
     *
     * @param id the user ID
     * @return no content response
     */
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    @DeleteMapping("/public/delete-user/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }
}
