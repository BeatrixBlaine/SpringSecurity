package com.springsecuritycourse.mysecurityapp.config;

import com.springsecuritycourse.mysecurityapp.entity.Customer;
import com.springsecuritycourse.mysecurityapp.repository.CustomerRepository;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

// Using OAuth2 Resource Server
// @Service
public class CustomUserDetailsServiceImpl implements UserDetailsService {

    private final CustomerRepository customerRepository;

    public CustomUserDetailsServiceImpl(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        Customer tempCustomer = customerRepository.findByEmail(username).orElseThrow(
                () -> new UsernameNotFoundException("User not found"));

        List<GrantedAuthority> authorities = tempCustomer.getAuthorities().stream()
                .map(authority -> new SimpleGrantedAuthority(authority.getName()))
                .collect(Collectors.toList());

        return new User(tempCustomer.getEmail(), tempCustomer.getPwd(), authorities);
    }
}
