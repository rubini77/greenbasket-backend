package com.hcl.ecommerce.service;

import com.hcl.ecommerce.entity.User;
import com.hcl.ecommerce.exception.ResourceAlreadyExistsException;
import com.hcl.ecommerce.payload.LoginRequestDTO;
import com.hcl.ecommerce.payload.LoginResponseDTO;
import com.hcl.ecommerce.payload.RegisterRequestDTO;
import com.hcl.ecommerce.payload.RegisterResponseDTO;
import com.hcl.ecommerce.repository.UserRepository;
import com.hcl.ecommerce.security.JwtUtils;
import com.hcl.ecommerce.security.service.UserDetailsImpl;
import com.hcl.ecommerce.service.impl.AuthServiceImpl;
import com.hcl.ecommerce.util.UserConverter;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Collections;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private UserConverter userConverter;

    @Mock
    private CartService cartService;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private JwtUtils jwtUtils;

    @Mock
    private AuthenticationManager authenticationManager;

    @InjectMocks
    private AuthServiceImpl authService;

    @Test
    void testRegister_Success() {
        RegisterRequestDTO requestDTO = new RegisterRequestDTO();
        requestDTO.setUserName("testuser");
        requestDTO.setEmail("test@example.com");
        requestDTO.setPassword("password");

        User user = new User();
        user.setUserId(1L);
        user.setUserName("testuser");
        user.setEmail("test@example.com");

        RegisterResponseDTO responseDTO = new RegisterResponseDTO();
        responseDTO.setUserId(1L);

        when(userRepository.existsByUserName("testuser")).thenReturn(false);
        when(userRepository.existsByEmail("test@example.com")).thenReturn(false);
        when(userConverter.convertToEntity(requestDTO)).thenReturn(user);
        when(passwordEncoder.encode("password")).thenReturn("encodedPassword");
        when(userRepository.save(any(User.class))).thenReturn(user);
        when(userConverter.convertToRegisterResponseDto(user)).thenReturn(responseDTO);
        
        // Mock cart service call
        when(cartService.createCart(any())).thenReturn(null);

        RegisterResponseDTO result = authService.register(requestDTO);

        assertNotNull(result);
        assertEquals(1L, result.getUserId());
        verify(userRepository, times(1)).save(any(User.class));
        verify(cartService, times(1)).createCart(any());
    }

    @Test
    void testRegister_UserNameExists() {
        RegisterRequestDTO requestDTO = new RegisterRequestDTO();
        requestDTO.setUserName("existinguser");

        when(userRepository.existsByUserName("existinguser")).thenReturn(true);

        assertThrows(ResourceAlreadyExistsException.class, () -> {
            authService.register(requestDTO);
        });
    }

    @Test
    void testRegister_EmailExists() {
        RegisterRequestDTO requestDTO = new RegisterRequestDTO();
        requestDTO.setUserName("testuser");
        requestDTO.setEmail("existing@example.com");

        when(userRepository.existsByUserName("testuser")).thenReturn(false);
        when(userRepository.existsByEmail("existing@example.com")).thenReturn(true);

        assertThrows(ResourceAlreadyExistsException.class, () -> {
            authService.register(requestDTO);
        });
    }
}