package com.todo.services;

import com.todo.dtos.requests.UserLoginRequest;
import com.todo.dtos.requests.UserRegistrationRequest;
import com.todo.dtos.responses.UserResponse;
import com.todo.exception.InvalidCredentialsException;
import com.todo.exception.UserNotFoundException;
import com.todo.models.User;
import com.todo.repositories.UserRepository;
import com.todo.utils.PasswordHasher;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;

    @Autowired
    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserResponse register(UserRegistrationRequest request) {

        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new IllegalArgumentException("Email already in use");
        }

        User user = new User();
        user.setName(request.getName());
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(PasswordHasher.hashPassword(request.getPassword()));

        User savedUser = userRepository.save(user);

        UserResponse response = new UserResponse();
        response.setId(savedUser.getId());
        response.setName(savedUser.getName());
        response.setUsername(savedUser.getUsername());
        response.setEmail(savedUser.getEmail());
        return response;
    }


    public UserResponse login(UserLoginRequest request){
        User user = userRepository.findByEmail(request.getEmail()).orElseThrow(() -> new UserNotFoundException("User not found"));

        if (!PasswordHasher.checkPassword(request.getPassword(), user.getPassword())) {
            throw new InvalidCredentialsException("Invalid email or password");
        }
        UserResponse response = new UserResponse();
        response.setId(user.getId());
//        response.setName(user.getName());
        response.setUsername(user.getUsername());
        response.setEmail(user.getEmail());
        return response;
    }

    public UserResponse getUserById(String id){
        User user = userRepository.findById(id).orElseThrow(() -> new UserNotFoundException("User not found"));

        UserResponse response = new UserResponse();
        response.setId(user.getId());
        response.setName(user.getName());
        response.setUsername(user.getUsername());
        response.setEmail(user.getEmail());
        return response;
    }


}
