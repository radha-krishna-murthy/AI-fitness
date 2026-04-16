package com.fitness.userService.controller;

import com.fitness.userService.dto.UserResponse;
import com.fitness.userService.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
//@AllArgsConstructor
//@NoArgsConstructor
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/{userId}")
    public ResponseEntity<UserResponse> getUserProfile(@PathVariable  String userId){
        return ResponseEntity.ok(userService.getUserProfile(userId));
    }
    @GetMapping("/{userId}/validate")
    public ResponseEntity<Boolean> validateUser(@PathVariable  String userId){
        return ResponseEntity.ok(userService.validateuser(userId));
    }

}
