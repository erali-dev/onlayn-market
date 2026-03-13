package org.example.market.utils;

import org.example.market.entity.User;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import java.math.BigDecimal;


public class CommonUtils {
    private CommonUtils() {
    }

    public static Long getCurrentUserId() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication != null && authentication.isAuthenticated()) {
            Object principal = authentication.getPrincipal();

            if (principal instanceof User user) {
                return user.getId();
            }


        }
        return null;

    }
    public static BigDecimal getCurrentUserMoney() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null && authentication.isAuthenticated()) {
            Object principal = authentication.getPrincipal();
            if (principal instanceof User user) { // Java 17+ pattern matching
                return user.getBalance();
            }
        }
        return BigDecimal.ZERO;
    }
}
