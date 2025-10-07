package com.example.userservice.service;

import com.example.userservice.dto.UserDTO;
import com.example.userservice.dto.UserInputDTO;

public interface UserService {
    
    UserDTO createUser(UserInputDTO userInputDTO);
    
    UserDTO getUser(Long id);
    
    UserDTO updateUser(Long id, UserInputDTO userInputDTO);
}