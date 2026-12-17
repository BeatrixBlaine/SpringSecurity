package com.springsecuritycourse.mysecurityapp.service.impl;

import com.springsecuritycourse.mysecurityapp.dto.LoginRequest;
import com.springsecuritycourse.mysecurityapp.dto.LoginResponse;
import com.springsecuritycourse.mysecurityapp.entity.Customer;
import com.springsecuritycourse.mysecurityapp.repository.CustomerRepository;
import com.springsecuritycourse.mysecurityapp.service.CustomerService;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.Date;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private String jwtSecret;

    public CustomerServiceImpl(CustomerRepository customerRepository,
                               PasswordEncoder passwordEncoder,
                               AuthenticationManager authenticationManager,
                               @Value("${jwt.secret}")String jwtSecret) {
        this.customerRepository = customerRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtSecret = jwtSecret;
    }

    @Override
    public Optional<Customer> findByEmail(String email) {
        return customerRepository.findByEmail(email);
    }

    @Override
    public Customer save(Customer customer) {

        String hashedPassword = passwordEncoder.encode(customer.getPwd());
        customer.setPwd(hashedPassword);
        customer.setCreateDt(LocalDate.now());

        return customerRepository.save(customer);
    }

    // Custom Login System with JWT build
    @Override
    public LoginResponse login(LoginRequest loginRequest) {
        String jwt = null;

        // Create temp authentication object with username and password from request
        Authentication tempAuthentication = UsernamePasswordAuthenticationToken.unauthenticated(loginRequest.username(), loginRequest.password());

        // authenticate the temp object by passing the tempAuthentication into authenticationManager
        Authentication authentication = authenticationManager.authenticate(tempAuthentication);

        if (null != tempAuthentication && authentication.isAuthenticated()) {
            Date now = new Date();
            Date expiration = new Date(now.getTime() + 3600000L);
            SecretKey secretKey = Keys.hmacShaKeyFor(jwtSecret.getBytes(StandardCharsets.UTF_8));

            // Build Token
            jwt = Jwts.builder().issuer("Security App").subject("JWT Token")
                    .claim("username", authentication.getName())
                    .claim("authorities", authentication.getAuthorities().stream()
                            .map(GrantedAuthority::getAuthority)
                            .collect(Collectors.joining(",")))
                    .issuedAt(now)
                    .expiration(expiration)
                    .signWith(secretKey).compact();
        }

        return new LoginResponse("Success", jwt);
    }
}
