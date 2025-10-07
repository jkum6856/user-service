package com.example.userservice.service;

import com.example.userservice.dto.UserDTO;
import com.example.userservice.dto.UserInputDTO;
import com.example.userservice.entity.User;
import com.example.userservice.exception.BadRequestException;
import com.example.userservice.exception.ResourceNotFoundException;
import com.example.userservice.mappers.UserMapper;
import com.example.userservice.repository.UserRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

   
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public UserDTO createUser(UserInputDTO userInputDTO) {
        if (userRepository.existsByEmail(userInputDTO.getEmail())) {
            throw new BadRequestException("Email already exists");
        }

        User user = userMapper.toEntity(userInputDTO);
        
        user =  userRepository.save(user);
        
        return userMapper.toDTO(user);
    }

    @Override
    public UserDTO getUser(Long id) {
        System.out.println("Called");
        System.out.println("ID "+ id);
        User user = userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User not found"));
        System.out.println("User "+user);
        return userMapper.toDTO(user);
    }

    @Override
    public UserDTO updateUser(Long id, UserInputDTO userInputDTO) {
    User user = userRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("User not found"));

    
    if (userInputDTO.getEmail() != null && !userInputDTO.getEmail().equals(user.getEmail())) {
        if (userRepository.existsByEmail(userInputDTO.getEmail())) {
            throw new BadRequestException("Email already exists");
        }
    }

    
    if (userInputDTO.getUsername() == null || userInputDTO.getUsername().trim().isEmpty()) {
        throw new BadRequestException("User name is required");
    }


    userMapper.updateUserFromDTO(userInputDTO, user);


    userRepository.save(user);

    return userMapper.toDTO(user);
}

}