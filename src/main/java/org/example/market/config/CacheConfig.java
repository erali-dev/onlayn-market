package org.example.market.config;

import org.springframework.cache.interceptor.KeyGenerator;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.lang.reflect.Method;

@Configuration
public class CacheConfig {
    @Bean("pdpKeyGenerator")
    public KeyGenerator keyGenerator() {
        return (Object target, Method method, Object... params) -> {
            StringBuilder sb = new StringBuilder();
            sb.append(method.getName()); // getFilteredProducts
            for (Object obj : params) {
                // Agar parametr null bo'lsa "empty" deb yozadi, xato bermaydi
                sb.append("_").append(obj != null ? obj.toString() : "empty");
            }
            return sb.toString();
        };
    }
}