package com.fitness.UserService.controller;

import com.fitness.UserService.dto.RegisterRequest;
import com.fitness.UserService.dto.UserResponse;
import com.fitness.UserService.service.UserService;
import jakarta.validation.Valid;
import org.hibernate.boot.model.process.internal.UserTypeResolution;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/users")
public class UserController {

    private final UserService userService;
    public UserController(UserService userService){
        this.userService =userService;
    }

    @GetMapping("/{userid}")
    public ResponseEntity<UserResponse> getUserProfile(@PathVariable String userid){
        return ResponseEntity.ok(UserService.getUserProfile(userid));
    }

    @GetMapping("/register")
    public ResponseEntity<UserResponse> register
            (@Valid @RequestBody RegisterRequest request){
        return ResponseEntity.ok(userService.register(request));

    }

}
