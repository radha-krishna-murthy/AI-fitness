package com.fitness.userService.service;

import com.fitness.userService.Mapper.UserResponseMapper;
import com.fitness.userService.dto.RegisterRequest;
import com.fitness.userService.dto.UserResponse;
import com.fitness.userService.model.User;
import com.fitness.userService.repo.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService implements IUserService {

    private final UserRepo userRepo;
    private final UserResponseMapper userResponseMapper;
    private final PasswordEncoder passwordEncoder;

    @Override
    public UserResponse getUserProfile(String id) {
        return userRepo.findById(id)
                .map(userResponseMapper::userToUserResponseMapper)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    @Override
    public UserResponse register(RegisterRequest request) {
        if(userRepo.existsByEmail(request.getEmail())){
            throw new RuntimeException("Email already exists");
        }
        User user = new User();
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());

        User savedUser = userRepo.save(user);
        return userResponseMapper.userToUserResponseMapper(savedUser);
    }

    @Override
    public Boolean validateuser(String userId) {
        return userRepo.existsById(userId);
    }
}
