package com.example.userservice.controller;

import com.example.userservice.dto.UserDTO;
import com.example.userservice.dto.UserInputDTO;
import com.example.userservice.exception.BadRequestException;
import com.example.userservice.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping
    public ResponseEntity<UserDTO> createUser(@Valid @RequestBody UserInputDTO userInput) {
        UserDTO user = userService.createUser(userInput);
        return ResponseEntity.status(201).body(user);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDTO> getUser(@PathVariable Long id) {
        UserDTO user = userService.getUser(id);
        return ResponseEntity.ok(user);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserDTO> updateUser(@PathVariable Long id, @Valid @RequestBody UserInputDTO userUpdateInput) {
        if (userUpdateInput.getUsername() == null && userUpdateInput.getEmail() == null) {
            throw new BadRequestException("At least one field (username or email) must be provided");
        }
        UserDTO user = userService.updateUser(id, userUpdateInput);
        return ResponseEntity.ok(user);
    }
}