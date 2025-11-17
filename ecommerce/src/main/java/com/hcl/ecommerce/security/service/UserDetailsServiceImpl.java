package com.hcl.ecommerce.security.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.hcl.ecommerce.entity.User;
import com.hcl.ecommerce.repository.UserRepository;

/**
 * Service implementation for loading user details during authentication.
 * Implements Spring Security's UserDetailsService interface.
 * 
 * @author Rubini S
 * @version 1.0
 */
@Service
public class UserDetailsServiceImpl implements UserDetailsService {
    
    @Autowired
    private UserRepository usersRepository;

    /**
     * Loads user by email address during authentication.
     *
     * @param email the email address identifying the user
     * @return UserDetails implementation with user information
     * @throws UsernameNotFoundException if user is not found with the given email
     */
    @Override
    @Transactional
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User user = usersRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with email: " + email));
        return UserDetailsImpl.build(user);
    }
}