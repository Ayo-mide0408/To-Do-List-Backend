package com.todo.controllers;

import com.todo.dtos.requests.UserLoginRequest;
import com.todo.dtos.requests.UserRegistrationRequest;
import com.todo.dtos.responses.UserResponse;
import com.todo.services.UserService;
import com.todo.services.UserServiceImpl;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {


    private final UserService userService;
    private final UserServiceImpl userServiceImpl;

    @Autowired
    public UserController(UserService userService, UserServiceImpl userServiceImpl) {
        this.userService = userService;
        this.userServiceImpl = userServiceImpl;
    }

    @PostMapping("/register")
    public UserResponse register(@Valid @RequestBody UserRegistrationRequest request){
        return userServiceImpl.register(request);
    }

    @PostMapping("/login")
    public UserResponse login(@Valid @RequestBody UserLoginRequest request){
        return userServiceImpl.login(request);
    }

    @GetMapping("/{id}")
    public UserResponse getUserById(@PathVariable String id) {
        return userServiceImpl.getUserById(id);
    }

}
