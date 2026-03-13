package org.example.market.mapper;


import org.example.market.entity.User;
import org.example.market.payload.UserResponseDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserResponseDTO toDto(User user);
    User toEntity(UserResponseDTO userResponseDTO);

}
