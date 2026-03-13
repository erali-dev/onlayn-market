package org.example.market.enums;

import lombok.Getter;

@Getter
public enum UserStatus {
    ADMIN("ADMIN"),
    USER("USER");
    private final String value;


    UserStatus(String value) {
        this.value = value;
    }

}
