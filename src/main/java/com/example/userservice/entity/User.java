package com.example.userservice.entity;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import com.example.userservice.enums.UserRole;

import jakarta.persistence.*;

@Entity
@Data
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotBlank(message = "Username is required")
    private String username;

    @NotBlank(message = "Email is required")
    @Email(message = "Email must be valid")
    private String email;

    @Enumerated(EnumType.STRING)
    private UserRole role;

    // Address fields
    private String street;
    private String city;
    private String state;
    private String zipCode;
    private String country;
}