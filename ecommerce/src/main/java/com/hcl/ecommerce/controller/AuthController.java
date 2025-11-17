
package com.hcl.ecommerce.controller;

import com.hcl.ecommerce.payload.LoginResponseDTO;
import com.hcl.ecommerce.payload.LoginRequestDTO;
import com.hcl.ecommerce.payload.RegisterRequestDTO;
import com.hcl.ecommerce.payload.RegisterResponseDTO;
import com.hcl.ecommerce.service.AuthService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

/**
 * REST controller for authentication-related endpoints.
 * <p>
 * Handles user sign-in, sign-up, sign-out, and retrieval of current user information.
 */
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    AuthService authService;

    /**
     * Authenticates a user and returns login response data.
     *
     * @param loginRequest the login request payload
     * @param servletResponse the HTTP servlet response
     * @return login response DTO
     */
    @PostMapping("/signin")
    public ResponseEntity<LoginResponseDTO> authenticateUser(@RequestBody LoginRequestDTO loginRequest,
                                                            HttpServletResponse servletResponse) {
        LoginResponseDTO result = authService.login(loginRequest, servletResponse);
        return ResponseEntity.ok(result);
    }

    /**
     * Registers a new user and returns registration response data.
     *
     * @param signUpRequest the registration request payload
     * @return registration response DTO
     */
    @PostMapping("/signup")
    public ResponseEntity<RegisterResponseDTO> registerUser(@Valid @RequestBody RegisterRequestDTO signUpRequest) {
        return ResponseEntity.ok(authService.register(signUpRequest));
    }

    /**
     * Retrieves the username of the currently authenticated user.
     *
     * @param authentication the authentication object
     * @return the current user's username, or empty string if not authenticated
     */
    @GetMapping("/username")
    public String currentUserName(Authentication authentication) {
        if (authentication != null)
            return authentication.getName();
        else
            return "";
    }

    /**
     * Retrieves details of the currently authenticated user.
     *
     * @param request the HTTP servlet request
     * @return login response DTO with user details
     */
    @GetMapping("/user")
    public ResponseEntity<LoginResponseDTO> getUserDetails(HttpServletRequest request) {
        return ResponseEntity.ok().body(authService.getCurrentUserDetails(request));
    }

    /**
     * Signs out the current user.
     *
     * @param servletResponse the HTTP servlet response
     * @return a message indicating sign-out status
     */
    @PostMapping("/signout")
    public ResponseEntity<String> signoutUser(HttpServletResponse servletResponse) {
        return ResponseEntity.ok().body(authService.logoutUser(servletResponse));
    }
}
