package com.fitness.userService.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor

public class RegisterRequest {
    @NotBlank(message = "email is required")
    private String email;
    @Size(min=6,max=25)
    private String password;
    private String firstName;
    private String lastName;
}
