package com.example.userservice.dto;

import jakarta.validation.constraints.Email;
import lombok.Data;

@Data
public class UserUpdateInputDTO {
    private String username;

    @Email(message = "Email must be valid")
    private String email;
    
    // Address fields (optional for updates)
    private String street;
    private String city;
    private String state;
    private String zipCode;
    private String country;
}