package com.hcl.ecommerce.service;

import com.hcl.ecommerce.payload.LoginRequestDTO;
import com.hcl.ecommerce.payload.LoginResponseDTO;
import com.hcl.ecommerce.payload.RegisterRequestDTO;
import com.hcl.ecommerce.payload.RegisterResponseDTO;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;

/**
 * Service interface for authentication operations including registration, login,
 * user details retrieval, and logout functionality.
 * 
 * @author Rubini S
 * @version 1.0
 */
public interface AuthService {

    /**
     * Registers a new user in the system.
     *
     * @param registerRequest the registration request containing user details
     * @return the registration response with user information and status
     */
    RegisterResponseDTO register(@Valid RegisterRequestDTO registerRequest);

    /**
     * Authenticates a user and creates a login session.
     *
     * @param loginRequest the login request containing credentials
     * @param servletResponse the HTTP response for setting authentication tokens
     * @return the login response with user details and authentication status
     */
    LoginResponseDTO login(LoginRequestDTO loginRequest, HttpServletResponse servletResponse);

    /**
     * Retrieves details of the currently authenticated user.
     *
     * @param request the HTTP request containing authentication information
     * @return the login response with current user details
     */
    LoginResponseDTO getCurrentUserDetails(HttpServletRequest request);

    /**
     * Logs out the current user by invalidating the session.
     *
     * @param response the HTTP response for clearing authentication tokens
     * @return a message indicating successful logout
     */
    String logoutUser(HttpServletResponse response);
}