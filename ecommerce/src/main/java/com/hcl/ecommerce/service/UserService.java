package com.hcl.ecommerce.service;

import java.util.List;
import com.hcl.ecommerce.payload.UserRequestDTO;
import com.hcl.ecommerce.payload.UserResponseDTO;

/**
 * Service interface for user operations including creation, retrieval,
 * updating, and deletion of user accounts.
 * 
 * @author Rubini S
 * @version 1.0
 */
public interface UserService {
    
    UserResponseDTO addUser(UserRequestDTO userRequest);
    
    List<UserResponseDTO> getAllUsers();

    UserResponseDTO updateUser(Long userId, UserRequestDTO userRequest);

    void deleteUser(Long userId);
    
    UserResponseDTO getUserById(Long userId);
}