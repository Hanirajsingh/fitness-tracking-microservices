package com.fitness.UserService.service;

import com.fitness.UserService.dto.RegisterRequest;
import com.fitness.UserService.dto.UserResponse;
import com.fitness.UserService.model.User;
import com.fitness.UserService.repository.UserRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class UserService {


    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserResponse register(@Valid RegisterRequest request) {

                // 1. Check if email already exists
                if (userRepository.existsByEmail(request.getEmail())) {
                    throw new RuntimeException("Email already registered");
                }

                // 2. Create User object
                User user = new User();

                user.setFirstName(request.getFirstName());
                user.setLastName(request.getLastName());
                user.setEmail(request.getEmail());

                // 3. Encode password
                user.setPassword(
                        passwordEncoder.encode(request.getPassword())
                );

                // 4. Save user in database
                User savedUser = userRepository.save(user);

                // 5. Prepare response
                return new UserResponse(
                        savedUser.getId(),
                        savedUser.getEmail(),
                        savedUser.getFirstName(),
                        savedUser.getLastName(),
                        "User registered successfully"
                );
            }
        }


