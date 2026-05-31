package com.yamen.java_careers.Auth.DTO;

import com.yamen.java_careers.User.Entity.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class RegisterRequest {

    @NotBlank(message = "Full name is required")
    private String fullName;
    @Email
    @NotBlank
    private String email;
    @NotBlank
    private String password;
    private Role role;


}
