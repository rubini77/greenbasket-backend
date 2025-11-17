package com.hcl.ecommerce.service.impl;

import java.time.Duration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.hcl.ecommerce.entity.AppRole;
import com.hcl.ecommerce.entity.User;
import com.hcl.ecommerce.exception.ResourceAlreadyExistsException;
import com.hcl.ecommerce.payload.CartRequestDTO;
import com.hcl.ecommerce.payload.LoginRequestDTO;
import com.hcl.ecommerce.payload.LoginResponseDTO;
import com.hcl.ecommerce.payload.RegisterRequestDTO;
import com.hcl.ecommerce.payload.RegisterResponseDTO;
import com.hcl.ecommerce.repository.UserRepository;
import com.hcl.ecommerce.security.JwtUtils;
import com.hcl.ecommerce.security.service.UserDetailsImpl;
import com.hcl.ecommerce.service.AuthService;
import com.hcl.ecommerce.service.CartService;
import com.hcl.ecommerce.util.UserConverter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;

/**
 * Implementation of the AuthService interface providing authentication
 * and authorization functionality including user registration, login,
 * session management, and logout operations.
 * 
 * @author Rubini S
 * @version 1.0
 */
@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    private UserRepository usersRepository;

    @Autowired
    private UserConverter userConverter;
    
    @Autowired
    private CartService cartService;

    @Autowired
    private PasswordEncoder encoder;

    @Autowired
    private JwtUtils jwtUtils;

    @Autowired
    private AuthenticationManager authenticationManager;

    /**
     * Authenticates a user and creates a login session with JWT token.
     * 
     * @param loginRequest the login request containing username and password
     * @param servletResponse the HTTP response for setting authentication cookie
     * @return login response with user details and authentication token
     * @throws RuntimeException if authentication fails due to bad credentials
     */
    @Override
    public LoginResponseDTO login(LoginRequestDTO loginRequest, HttpServletResponse servletResponse) {
        Authentication authentication = null;
        try {
            authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword()));
        } catch (AuthenticationException exception) {
            throw new RuntimeException("Bad credentials");
        }

        SecurityContextHolder.getContext().setAuthentication(authentication);
        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();

        String jwtToken = jwtUtils.generateTokenFromUsername(loginRequest.getUsername());

        ResponseCookie jwtCookie = ResponseCookie.from("jwt", jwtToken)
            .httpOnly(true)
            .secure(false)
            .path("/")
            .maxAge(Duration.ofDays(1))
            .sameSite("Lax")
            .build();

        servletResponse.addHeader(HttpHeaders.SET_COOKIE, jwtCookie.toString());

        List<String> roles = userDetails.getAuthorities().stream()
            .map(item -> item.getAuthority())
            .collect(Collectors.toList());

        LoginResponseDTO response = new LoginResponseDTO();
        response.setId(userDetails.getId());
        response.setUsername(userDetails.getUsername());
        response.setJwtToken(jwtToken);
        response.setCookie(jwtCookie.toString());
        response.setRoles(roles);

        return response;
    }

    /**
     * Registers a new user in the system with validation and automatic cart creation.
     * 
     * @param registerRequest the registration request containing user details
     * @return registration response with created user information
     * @throws ResourceAlreadyExistsException if username or email already exists
     */
    @Override
    public RegisterResponseDTO register(@Valid RegisterRequestDTO registerRequest) {
        if (usersRepository.existsByUserName(registerRequest.getUserName())) {
            throw new ResourceAlreadyExistsException("User", "name", registerRequest.getUserName());
        }

        if (usersRepository.existsByEmail(registerRequest.getEmail())) {
            throw new ResourceAlreadyExistsException("User", "name", registerRequest.getUserName());
        }
        
        User user = userConverter.convertToEntity(registerRequest);
        user.setPassword(encoder.encode(registerRequest.getPassword()));

        Set<AppRole> roles = new HashSet<>();
        if (registerRequest.getRoles() == null || registerRequest.getRoles().isEmpty()) {
            roles.add(AppRole.ROLE_USER);
            user.setRoles(roles);
        } else {
            if (registerRequest.getRoles().contains(AppRole.ROLE_USER)) {
                roles.add(AppRole.ROLE_USER);
            } else if (registerRequest.getRoles().contains(AppRole.ROLE_ADMIN)) {
                roles.add(AppRole.ROLE_ADMIN);
            }
            user.setRoles(roles);
        }

        usersRepository.save(user); 

        CartRequestDTO cartRequest = new CartRequestDTO();
        cartRequest.setUserId(user.getUserId());
        cartService.createCart(cartRequest);

        return userConverter.convertToRegisterResponseDto(user);
    }

    /**
     * Retrieves details of the currently authenticated user from security context.
     * 
     * @param request the HTTP request containing authentication header
     * @return login response with current user details
     */
    @Override
    public LoginResponseDTO getCurrentUserDetails(HttpServletRequest request) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || !authentication.isAuthenticated()
                || authentication.getPrincipal().equals("anonymousUser")) {
            Map<String, Object> map = new HashMap<>();
            map.put("message", "No user is currently logged in");
            map.put("status", false);
        }

        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
        List<String> roles = userDetails.getAuthorities().stream().map(item -> item.getAuthority())
                .collect(Collectors.toList());

        String jwtToken = null;
        String authHeader = request.getHeader("Authorization");
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            jwtToken = authHeader.substring(7);
        }

        ResponseCookie jwtCookie = ResponseCookie.from("jwt", jwtToken).httpOnly(true).secure(true).path("/")
                .maxAge(Duration.ofDays(1)).sameSite("Strict").build();

        LoginResponseDTO response = new LoginResponseDTO();
        response.setId(userDetails.getId());
        response.setUsername(userDetails.getUsername());
        response.setJwtToken(jwtToken);
        response.setCookie(jwtCookie.toString());
        response.setRoles(roles);

        return response;
    }

    /**
     * Logs out the current user by invalidating the JWT cookie.
     * 
     * @param response the HTTP response for clearing authentication cookie
     * @return success message indicating logout was successful
     */
    @Override
    public String logoutUser(HttpServletResponse response) {
        ResponseCookie cookie = ResponseCookie.from("jwt", "")
                .httpOnly(true)
                .secure(true)
                .path("/")
                .maxAge(0)
                .sameSite("Strict").build();

        response.addHeader(HttpHeaders.SET_COOKIE, cookie.toString());
        return "Logout successful";
    }
}