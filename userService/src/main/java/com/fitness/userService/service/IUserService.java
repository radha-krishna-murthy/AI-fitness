package com.fitness.userService.service;

import com.fitness.userService.dto.RegisterRequest;
import com.fitness.userService.dto.UserResponse;

public interface IUserService {
    public UserResponse getUserProfile(String id);

    public UserResponse register(RegisterRequest request);

    Boolean validateuser(String userId);
}
