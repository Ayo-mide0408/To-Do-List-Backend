package com.todo.services;

import com.todo.dtos.requests.UserLoginRequest;
import com.todo.dtos.requests.UserRegistrationRequest;
import com.todo.dtos.responses.UserResponse;
import com.todo.exception.InvalidCredentialsException;
import com.todo.exception.UserNotFoundException;
import com.todo.models.User;
import com.todo.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service

public interface UserService {
}
