package com.hcl.ecommerce.payload;

import java.util.List;

/**
 * Data Transfer Object for login responses.
 * 
 * @author Rubini S
 * @version 1.0
 */
public class LoginResponseDTO {
    private Long id;
    private String username;
    private List<String> roles;
    private String cookie;
    private String jwtToken;
    
    public LoginResponseDTO() {
    }
    
    public LoginResponseDTO(Long id, String username, List<String> roles, String cookie, String jwtToken) {
        this.id = id;
        this.username = username;
        this.roles = roles;
        this.cookie = cookie;
        this.jwtToken = jwtToken;
    }
    
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getUsername() {
        return username;
    }
    
    public void setUsername(String username) {
        this.username = username;
    }
    
    public List<String> getRoles() {
        return roles;
    }
    
    public void setRoles(List<String> roles) {
        this.roles = roles;
    }
    
    public String getCookie() {
        return cookie;
    }
    
    public void setCookie(String cookie) {
        this.cookie = cookie;
    }
    
    public String getJwtToken() {
        return jwtToken;
    }
    
    public void setJwtToken(String jwtToken) {
        this.jwtToken = jwtToken;
    }
    
    @Override
    public String toString() {
        return "LoginResponseDTO [id=" + id + ", username=" + username + ", roles=" + roles + 
               ", cookie=" + cookie + ", jwtToken=" + jwtToken + "]";
    }
}