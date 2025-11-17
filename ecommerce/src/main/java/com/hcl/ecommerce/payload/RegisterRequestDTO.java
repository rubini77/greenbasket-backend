package com.hcl.ecommerce.payload;

import java.util.Set;
import com.hcl.ecommerce.entity.AppRole;

/**
 * Data Transfer Object for user registration requests.
 * 
 * @author Rubini S
 * @version 1.0
 */
public class RegisterRequestDTO {
    private String userName;
    private String email;
    private String password;
    private String address;
    private Set<AppRole> roles;
    
    public RegisterRequestDTO() {
    }
    
    public RegisterRequestDTO(String userName, String email, String password, 
                             String address, Set<AppRole> roles) {
        this.userName = userName;
        this.email = email;
        this.password = password;
        this.address = address;
        this.roles = roles;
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
    
    public String getPassword() {
        return password;
    }
    
    public void setPassword(String password) {
        this.password = password;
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
        return "RegisterRequestDTO [userName=" + userName + ", email=" + email + 
               ", password=" + password + ", address=" + address + ", roles=" + roles + "]";
    }
}