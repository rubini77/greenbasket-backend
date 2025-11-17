package com.hcl.ecommerce.payload;

import java.util.Set;
import com.hcl.ecommerce.entity.AppRole;

/**
 * Data Transfer Object for user registration responses.
 * 
 * @author Rubini S
 * @version 1.0
 */
public class RegisterResponseDTO {
    private Long userId;
    private String userName;
    private String email;
    private String address;
    private Set<AppRole> roles;
    
    public RegisterResponseDTO() {
    }
    
    public RegisterResponseDTO(Long userId, String userName, String email, 
                              String address, Set<AppRole> roles) {
        this.userId = userId;
        this.userName = userName;
        this.email = email;
        this.address = address;
        this.roles = roles;
    }
    
    public Long getUserId() {
        return userId;
    }
    
    public void setUserId(Long userId) {
        this.userId = userId;
    }
    
    public String getUserName() {
        return userName;
    }
    
    public void setUserName(String userName) {
        this.userName = userName;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getAddress() {
        return address;
    }
    
    public void setAddress(String address) {
        this.address = address;
    }
    
    public Set<AppRole> getRoles() {
        return roles;
    }
    
    public void setRoles(Set<AppRole> roles) {
        this.roles = roles;
    }
    
    @Override
    public String toString() {
        return "RegisterResponseDTO [userId=" + userId + ", userName=" + userName + 
               ", email=" + email + ", address=" + address + ", roles=" + roles + "]";
    }
}