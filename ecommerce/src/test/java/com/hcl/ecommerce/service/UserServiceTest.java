package com.hcl.ecommerce.service;

import com.hcl.ecommerce.entity.User;
import com.hcl.ecommerce.exception.ResourceAlreadyExistsException;
import com.hcl.ecommerce.exception.UserNotFoundException;
import com.hcl.ecommerce.payload.UserRequestDTO;
import com.hcl.ecommerce.payload.UserResponseDTO;
import com.hcl.ecommerce.repository.UserRepository;
import com.hcl.ecommerce.service.impl.UserServiceImpl;
import com.hcl.ecommerce.util.UserConverter;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private UserConverter userConverter;

    @InjectMocks
    private UserServiceImpl userService;

    @Test
    void testAddUser_Success() {
        UserRequestDTO requestDTO = new UserRequestDTO();
        requestDTO.setUserName("testuser");
        requestDTO.setEmail("test@example.com");

        User user = new User();
        user.setUserId(1L);

        UserResponseDTO responseDTO = new UserResponseDTO();
        responseDTO.setUserId(1L);

        when(userRepository.existsByUserName("testuser")).thenReturn(false);
        when(userRepository.existsByEmail("test@example.com")).thenReturn(false);
        when(userConverter.convertToEntity(requestDTO)).thenReturn(user);
        when(userRepository.save(user)).thenReturn(user);
        when(userConverter.convertToResponseDto(user)).thenReturn(responseDTO);

        UserResponseDTO result = userService.addUser(requestDTO);

        assertNotNull(result);
        assertEquals(1L, result.getUserId());
        verify(userRepository, times(1)).save(user);
    }

    @Test
    void testAddUser_UserNameExists() {
        UserRequestDTO requestDTO = new UserRequestDTO();
        requestDTO.setUserName("existinguser");

        when(userRepository.existsByUserName("existinguser")).thenReturn(true);

        assertThrows(ResourceAlreadyExistsException.class, () -> {
            userService.addUser(requestDTO);
        });

        // Verify that save was never called
        verify(userRepository, never()).save(any(User.class));
    }

    @Test
    void testGetUserById_Success() {
        User user = new User();
        user.setUserId(1L);
        UserResponseDTO responseDTO = new UserResponseDTO();
        responseDTO.setUserId(1L);

        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(userConverter.convertToResponseDto(user)).thenReturn(responseDTO);

        UserResponseDTO result = userService.getUserById(1L);

        assertNotNull(result);
        assertEquals(1L, result.getUserId());
    }

    @Test
    void testGetUserById_NotFound() {
        when(userRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(UserNotFoundException.class, () -> {
            userService.getUserById(1L);
        });
    }

    @Test
    void testGetAllUsers() {
        User user = new User();
        UserResponseDTO responseDTO = new UserResponseDTO();

        when(userRepository.findAll()).thenReturn(Collections.singletonList(user));
        when(userConverter.convertToResponseDto(user)).thenReturn(responseDTO);

        List<UserResponseDTO> result = userService.getAllUsers();

        assertNotNull(result);
        assertEquals(1, result.size());
    }

    @Test
    void testDeleteUser_Success() {
        User user = new User();
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));

        userService.deleteUser(1L);

        verify(userRepository, times(1)).deleteById(1L);
    }

    @Test
    void testDeleteUser_NotFound() {
        when(userRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(UserNotFoundException.class, () -> {
            userService.deleteUser(1L);
        });

        verify(userRepository, never()).deleteById(1L);
    }
}