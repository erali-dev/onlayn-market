package org.example.market.payload;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;



import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CartCreateDTO {

    @NotNull(message = "Foydalanuvchi ID-si bo'sh bo'lishi mumkin emas")
    private Long userId;

    @NotNull(message = "Mahsulot ID-si bo'sh bo'lishi mumkin emas")
    private Long productId;

    @NotNull(message = "Miqdor ko'rsatilishi shart")
    @Positive(message = "Miqdor 0 dan katta bo'lishi kerak")
    private Integer quantity;
}
