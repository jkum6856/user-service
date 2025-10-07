package com.example.userservice.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Data
public class UserDTO {
   
    private Long id;
    private String username;
    private String email;
    private String role;
    
    // Address fields
    private String street;
    private String city;
    private String state;
    private String zipCode;
    private String country;
}
