package org.example.market.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.market.entity.User; // 1. O'zingizning User entity-ngiz (muhim!)
import org.example.market.exception.UserNotFoundException;
import org.example.market.mapper.UserMapper;
import org.example.market.net.ApiResponse;
import org.example.market.payload.LoginDto;
import org.example.market.payload.RegisterDto;
import org.example.market.payload.UserResponseDTO;
import org.example.market.repository.UserRepository;
import org.example.market.security.JwtService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication; // 2. Spring Security Authentication (muhim!)
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;

    @Override
    public String login(LoginDto loginDto) {
        Authentication authenticate = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginDto.getPhone(),
                        loginDto.getPassword()
                )
        );

        // Kasting qilishdan oldin tekshiramiz
        Object principal = authenticate.getPrincipal();
        if (!(principal instanceof User user)) {
            throw new UserNotFoundException("Xatolik: Principal kutilgan User turi emas!");
        }

        return jwtService.generateToken(
                user.getPhone(),
                user.getId(),
                user.getBalance() != null ? user.getBalance() : BigDecimal.ZERO,
                user.getStatus().toString()
        );
    }

    @Override
    public ApiResponse<UserResponseDTO> register(RegisterDto registerDto) {
        if (userRepository.existsByUsername(registerDto.getUsername())) {
            return ApiResponse.error("Bu username allaqachon band");
        }
        if (userRepository.existsByPhone(registerDto.getPhone())) {
            return ApiResponse.error("Bu telefon raqami allaqachon ro'yxatdan o'tgan");
        }

        User user = new User();
        user.setUsername(registerDto.getUsername());
        user.setPassword(passwordEncoder.encode(registerDto.getPassword()));
        user.setEmail(registerDto.getEmail());
        user.setPhone(registerDto.getPhone());
        user.setBalance(BigDecimal.ZERO);
        user.setStatus(org.example.market.enums.UserStatus.USER);

        User savedUser = userRepository.save(user);
        return ApiResponse.success(userMapper.toDto(savedUser));
    }
}