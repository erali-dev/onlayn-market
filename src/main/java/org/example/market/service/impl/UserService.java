package org.example.market.service.impl;


import org.example.market.net.ApiResponse;
import org.example.market.payload.LoginDto;
import org.example.market.payload.RegisterDto;
import org.example.market.payload.UserResponseDTO;

public interface UserService {

    String login(LoginDto loginDto);
    ApiResponse<UserResponseDTO> register(RegisterDto registerDto);
}
