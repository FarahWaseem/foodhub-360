package com.foodhub.order.security;

import com.foodhub.order.enums.Role;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;

/**
 * Simple UserDetailsService for order-service
 * In a real scenario, this would fetch user details from customer-service or a shared auth service
 */
@Service
@RequiredArgsConstructor
public class SimpleUserDetailsService implements UserDetailsService {

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        // In a real implementation, this would call customer-service to validate the user
        // For now, we'll create a simple user with CUSTOMER role
        // The JWT token validation will ensure the user is authenticated
        return User.builder()
                .username(email)
                .password("") // Password not needed for JWT validation
                .authorities(Collections.singletonList(new SimpleGrantedAuthority(Role.CUSTOMER.getAuthority())))
                .build();
    }
}

