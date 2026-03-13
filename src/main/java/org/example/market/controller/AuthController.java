package org.example.market.controller;

import org.example.market.net.ApiResponse;
import org.example.market.payload.LoginDto;
import org.example.market.payload.RegisterDto;
import org.example.market.payload.UserResponseDTO;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public interface AuthController {

    @PostMapping("/login")
    String login(@RequestBody LoginDto loginDto);

    @PostMapping("/register")
    ApiResponse<UserResponseDTO> register(@RequestBody RegisterDto registerDto);


}
