package org.example.market.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.market.net.ApiResponse;
import org.example.market.payload.LoginDto;
import org.example.market.payload.RegisterDto;

import org.example.market.payload.UserResponseDTO;
import org.example.market.service.impl.UserService;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
public class AuthControllerImpl implements AuthController {

    private final UserService userService; // Interface orqali ulanish yaxshiroq

    @Override
    public String login(@Valid @RequestBody LoginDto loginDto) {
        return userService.login(loginDto);
    }

    @Override
    public ApiResponse<UserResponseDTO> register(@Valid @RequestBody RegisterDto registerDto) {
        return userService.register(registerDto);
    }
}