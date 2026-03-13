package org.example.market;

import jakarta.annotation.PostConstruct;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

import java.util.TimeZone;

@SpringBootApplication
@EnableCaching

public class MarketApplication {
    @PostConstruct
    public void init() {
        // Ilova ishga tushishi bilan vaqtni Toshkentga sozlaydi
        TimeZone.setDefault(TimeZone.getTimeZone("Asia/Tashkent"));
    }
    public static void main(String[] args) {
        SpringApplication.run(MarketApplication.class, args);


    }

}
