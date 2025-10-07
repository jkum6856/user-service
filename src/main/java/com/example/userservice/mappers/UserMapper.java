package com.example.userservice.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Mappings;

import com.example.userservice.dto.UserDTO;
import com.example.userservice.dto.UserInputDTO;
import com.example.userservice.entity.User;
import com.example.userservice.enums.UserRole;

@Mapper(componentModel = "spring")
public interface UserMapper {

    UserDTO toDTO(User user);

    @Mapping(target = "id", ignore = true)
    User toEntity(UserInputDTO userInputDTO);

    @Mappings({
        @Mapping(target = "id", ignore = true),      // Prevent overwriting ID
        @Mapping(target = "role", ignore = true),
    })
    void updateUserFromDTO(UserInputDTO dto, @MappingTarget User product);

    // Converts enum to lowercase string
    default String map(UserRole role) {
        return role == null ? null : role.name().toLowerCase();
    }


    // Converts lowercase string to uppercase enum
    default UserRole map(String role) {
        if (role == null) {
            return null;
        }
        try {
            return UserRole.valueOf(role.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid UserRole value: " + role, e);
            
        }
    }
}
