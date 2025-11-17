package com.hcl.ecommerce.entity;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.HashSet;
import java.util.Set;

class UserTest {

    @Test
    void testUserEntity() {
        User user = new User();
        user.setUserId(1L);
        user.setUserName("testuser");
        user.setEmail("test@example.com");
        user.setPassword("password");
        user.setAddress("Test Address");
        
        Set<AppRole> roles = new HashSet<>();
        roles.add(AppRole.ROLE_USER);
        user.setRoles(roles);

        assertEquals(1L, user.getUserId());
        assertEquals("testuser", user.getUserName());
        assertEquals("test@example.com", user.getEmail());
        assertEquals("password", user.getPassword());
        assertEquals("Test Address", user.getAddress());
        assertTrue(user.getRoles().contains(AppRole.ROLE_USER));
    }

    @Test
    void testUserToString() {
        User user = new User(1L, "testuser", "test@example.com", "password", 
                           "Test Address", new HashSet<>(), null);
        String toString = user.toString();
        
        assertTrue(toString.contains("testuser"));
        assertTrue(toString.contains("test@example.com"));
    }
}