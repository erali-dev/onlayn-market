package org.example.market.payload;



import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserCreateDTO {
        @NotBlank(message = "Username bo'sh bo'lishi mumkin emas")
        private String username;

        @NotNull(message = "Balans ko'rsatilishi shart")
        @PositiveOrZero(message = "Balans manfiy bo'lishi mumkin emas")
        private BigDecimal balance;
}


