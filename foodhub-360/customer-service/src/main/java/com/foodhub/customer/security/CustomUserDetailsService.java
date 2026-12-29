package com.foodhub.customer.security;

import com.foodhub.customer.entity.Customer;
import com.foodhub.customer.enums.Role;
import com.foodhub.customer.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Collections;

/**
 * Custom UserDetailsService implementation for JWT authentication
 */
@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final CustomerRepository customerRepository;

    /** Finds a customer by email when signing in, or by ID when reading a token. */
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Customer customer = customerRepository.findByEmail(username)
                .or(() -> customerRepository.findById(username))
                .orElseThrow(() -> new UsernameNotFoundException("Customer not found: " + username));

        return User.builder()
                .username(customer.getCustomerId())
                .password(customer.getPasswordHash())
                .authorities(getAuthorities(customer))
                .build();
    }

    private Collection<? extends GrantedAuthority> getAuthorities(Customer customer) {
        // Use role from customer entity, default to CUSTOMER if null
        Role role = customer.getRole() != null ? customer.getRole() : Role.CUSTOMER;
        return Collections.singletonList(new SimpleGrantedAuthority(role.getAuthority()));
    }
}

