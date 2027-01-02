package com.springsecuritycourse.mysecurityapp.controller;

import com.springsecuritycourse.mysecurityapp.dto.LoginRequest;
import com.springsecuritycourse.mysecurityapp.dto.LoginResponse;
import com.springsecuritycourse.mysecurityapp.entity.Customer;
import com.springsecuritycourse.mysecurityapp.exception.UserNotFoundException;
import com.springsecuritycourse.mysecurityapp.service.CustomerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api")
public class UserController {

    private final CustomerService customerService;

    public UserController(CustomerService customerService) {
        this.customerService = customerService;
    }

    // @PostMapping("/register")
    public ResponseEntity<String> registerUser(@RequestBody Customer customer) {

        try {
            Customer savedCustomer = customerService.save(customer);

            if(savedCustomer.getCustomerId() > 0) {
                return ResponseEntity.status(HttpStatus.CREATED).body("User successfully registered");
            } else {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("User registration failed");
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }

    }

    // Login endpoint with BasicAuthenticationFilter
    // Send the JWT in Header with JWTTokenGeneratorFilter
    // @GetMapping("/user")
    public Customer getUserDetailsAfterLogin(Authentication authentication) {

        Optional<Customer> customer = customerService.findByEmail(authentication.getName());

        return customer.orElseThrow(() -> new UserNotFoundException("User not found"));
    }

    // Login endpoint for manual authentication
    // Send the JWT in Body with ResponseEntity
    // @PostMapping("/login")
    public ResponseEntity<LoginResponse> apiLogin(@RequestBody LoginRequest loginRequest) {
        LoginResponse loginResponse = customerService.login(loginRequest);
        return ResponseEntity
                .status(HttpStatus.OK)
                .header("Authorization", loginResponse.jwtToken()) // in header
                .body(new LoginResponse(HttpStatus.OK.getReasonPhrase(), loginResponse.jwtToken())); // in body
    }

}
