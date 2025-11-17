package com.hcl.ecommerce.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.hcl.ecommerce.entity.User;
import com.hcl.ecommerce.exception.ResourceAlreadyExistsException;
import com.hcl.ecommerce.exception.UserNotFoundException;
import com.hcl.ecommerce.payload.UserRequestDTO;
import com.hcl.ecommerce.payload.UserResponseDTO;
import com.hcl.ecommerce.repository.UserRepository;
import com.hcl.ecommerce.service.UserService;
import com.hcl.ecommerce.util.UserConverter;

/**
 * Service implementation for user operations including creation, retrieval,
 * updating, and deletion of user accounts.
 * 
 * @author Rubini S
 * @version 1.0
 */
@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserConverter userConverter;

    @Autowired
    private UserRepository userRepository;

    /**
     * Creates a new user in the system.
     * 
     * @param userRequest the user request containing user details
     * @return the created user response DTO
     * @throws ResourceAlreadyExistsException if username already exists
     */
    @Override
    public UserResponseDTO addUser(UserRequestDTO userRequest) {
        if (userRepository.existsByUserName(userRequest.getUserName())) {
            throw new ResourceAlreadyExistsException("User", "name", userRequest.getUserName());
        }

        User user = userConverter.convertToEntity(userRequest);
        userRepository.save(user);
        return userConverter.convertToResponseDto(user);
    }

    /**
     * Retrieves all users from the system.
     * 
     * @return list of all user response DTOs
     */
    @Override
    public List<UserResponseDTO> getAllUsers() {
        List<UserResponseDTO> users = userRepository.findAll().stream()
                .map(userConverter::convertToResponseDto).toList();
        return users;
    }

    /**
     * Updates an existing user with new details.
     * 
     * @param userId the ID of the user to update
     * @param userRequest the user request containing updated details
     * @return the updated user response DTO
     * @throws UserNotFoundException if user is not found
     */
    @Override
    public UserResponseDTO updateUser(Long userId, UserRequestDTO userRequest) {
        User userToBeUpdated = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User", "userId", userId));
        userToBeUpdated.setUserName(userRequest.getUserName());
        userToBeUpdated.setEmail(userRequest.getEmail());
        userToBeUpdated.setPassword(userRequest.getPassword());
        userToBeUpdated.setAddress(userRequest.getAddress());
        userToBeUpdated.setRoles(userRequest.getRoles());
        userRepository.save(userToBeUpdated);
        return userConverter.convertToResponseDto(userToBeUpdated);
    }

    /**
     * Deletes a user from the system.
     * 
     * @param userId the ID of the user to delete
     * @throws UserNotFoundException if user is not found
     */
    @Override
    public void deleteUser(Long userId) {
        userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User", "userId", userId));
        userRepository.deleteById(userId);
    }

    /**
     * Retrieves a specific user by their ID.
     * 
     * @param userId the ID of the user to retrieve
     * @return the user response DTO
     * @throws UserNotFoundException if user is not found
     */
    @Override
    public UserResponseDTO getUserById(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User", "userId", userId));
        return userConverter.convertToResponseDto(user);
    }
}