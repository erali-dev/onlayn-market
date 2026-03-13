package org.example.market.payload;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class RegisterDto {
    @NotBlank(message = "Ism uzunligi kamida 3 tadan kam bolishi keremas ! ")
    private String username;
    @Pattern(
            regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&#^()_+=-]).{8,}$",
            message = "Parol kamida 8 ta belgi, 1 ta katta harf, 1 ta kichik harf, 1 ta raqam va 1 ta maxsus belgidan iborat bo'lishi kerak"
    )
    private String password;
    @NotBlank(message = "Emailni tog'ri krting")
    private String email;
    @NotBlank(message = "Telfon raqamni toliq krting")
    private String phone;
}
