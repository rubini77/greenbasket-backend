package com.hcl.ecommerce.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.hcl.ecommerce.entity.AppRole;
import com.hcl.ecommerce.entity.User;

/**
 * Repository interface for User entity operations.
 * 
 * @author Rubini S
 * @version 1.0
 */
@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    
    Optional<User> findByUserName(String name);
    
    Optional<User> findByEmail(String email);
    
    boolean existsByUserName(String userName);
    
    boolean existsByEmail(String email);
    
    Optional<AppRole> findByRoles(AppRole role);
}