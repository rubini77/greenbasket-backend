package com.hcl.ecommerce.entity;

import java.util.HashSet;
import java.util.Set;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Represents a user entity in the e-commerce system.
 * This entity maps to the "users" table in the database and contains
 * user information including authentication details and roles.
 * 
 * @author Rubini S
 * @version 1.0
 */
@Entity
@Table(name = "users")
public class User {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;

    @NotBlank
    @Size(max = 20)
    private String userName;

    @NotBlank
    @Size(max = 50)
    private String email;

    @NotBlank
    private String password;

    private String address;

    @Enumerated(EnumType.STRING)
    private Set<AppRole> roles = new HashSet<>();

    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL)
    private Cart cart;

    /**
     * Default constructor for JPA.
     */
    public User() {
    }

    /**
     * Constructs a new User with specified parameters.
     *
     * @param userId the user ID
     * @param userName the username
     * @param email the email address
     * @param password the password
     * @param address the user address
     * @param roles the set of user roles
     * @param cart the shopping cart associated with the user
     */
    public User(Long userId, String userName, String email, String password, 
                String address, Set<AppRole> roles, Cart cart) {
        this.userId = userId;
        this.userName = userName;
        this.email = email;
        this.password = password;
        this.address = address;
        this.roles = roles;
        this.cart = cart;
    }

    /**
     * Gets the user ID.
     *
     * @return the user ID
     */
    public Long getUserId() {
        return userId;
    }

    /**
     * Sets the user ID.
     *
     * @param userId the user ID to set
     */
    public void setUserId(Long userId) {
        this.userId = userId;
    }

    /**
     * Gets the username.
     *
     * @return the username
     */
    public String getUserName() {
        return userName;
    }

    /**
     * Sets the username.
     *
     * @param userName the username to set
     */
    public void setUserName(String userName) {
        this.userName = userName;
    }

    /**
     * Gets the email address.
     *
     * @return the email address
     */
    public String getEmail() {
        return email;
    }

    /**
     * Sets the email address.
     *
     * @param email the email address to set
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Gets the password.
     *
     * @return the password
     */
    public String getPassword() {
        return password;
    }

    /**
     * Sets the password.
     *
     * @param password the password to set
     */
    public void setPassword(String password) {
        this.password = password;
    }

    /**
     * Gets the address.
     *
     * @return the address
     */
    public String getAddress() {
        return address;
    }

    /**
     * Sets the address.
     *
     * @param address the address to set
     */
    public void setAddress(String address) {
        this.address = address;
    }

    /**
     * Gets the set of user roles.
     *
     * @return the set of roles
     */
    public Set<AppRole> getRoles() {
        return roles;
    }

    /**
     * Sets the set of user roles.
     *
     * @param roles the set of roles to set
     */
    public void setRoles(Set<AppRole> roles) {
        this.roles = roles;
    }

    /**
     * Gets the shopping cart associated with the user.
     *
     * @return the shopping cart
     */
    public Cart getCart() {
        return cart;
    }

    /**
     * Sets the shopping cart associated with the user.
     *
     * @param cart the shopping cart to set
     */
    public void setCart(Cart cart) {
        this.cart = cart;
    }

    /**
     * Returns a string representation of the user.
     *
     * @return string representation of this user
     */
    @Override
    public String toString() {
        return "User [userId=" + userId + ", userName=" + userName + ", email=" + email + ", password=" + password
                + ", address=" + address + ", roles=" + roles + ", cart=" + cart + "]";
    }
}