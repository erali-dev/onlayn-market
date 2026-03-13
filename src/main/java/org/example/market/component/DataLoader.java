package org.example.market.component;

import lombok.RequiredArgsConstructor;
import org.example.market.entity.User;
import org.example.market.enums.UserStatus;
import org.example.market.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.data.repository.Repository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@RequiredArgsConstructor
@Component
public class DataLoader implements CommandLineRunner {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        if(userRepository.count() == 0) {
            User user = new User();
            user.setUsername("Alibek");
            user.setPassword(passwordEncoder.encode("Ali_2026."));
            user.setBalance(BigDecimal.valueOf(50000000));
            user.setEmail("ali@gmail.com");
            user.setPhone("+9981112233");
            user.setStatus(UserStatus.ADMIN);
            userRepository.save(user);
        }
        }
    }


