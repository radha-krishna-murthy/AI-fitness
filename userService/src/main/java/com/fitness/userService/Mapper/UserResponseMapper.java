package com.fitness.userService.Mapper;

import com.fitness.userService.dto.UserResponse;
import com.fitness.userService.model.User;
import org.springframework.stereotype.Component;

@Component
public class UserResponseMapper {
    public UserResponse userToUserResponseMapper(User user){
        UserResponse userResponse=UserResponse.builder()
                .id(user.getId())
                .email(user.getEmail())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .createdAt(user.getCreatedAt())
                .build();
        return userResponse;
    }
}
