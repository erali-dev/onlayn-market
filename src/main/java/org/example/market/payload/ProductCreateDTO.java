package org.example.market.payload;


import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

import java.io.Serializable;
import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProductCreateDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    @NotBlank(message = "Mahsulot nomi bo'sh bo'lmasligi kerak")
    private String name;

    @NotNull(message = "Narx ko'rsatilishi shart")
    @Positive(message = "Narx 0 dan baland bo'lishi kerak")
    private BigDecimal price;

    @NotNull(message = "Ombordagi miqdor ko'rsatilishi shart")
    @Min(value = 0, message = "Miqdor manfiy bo'lishi mumkin emas")
    private Integer stockQuantity;
    @NotBlank(message = "Mahsulot haqida malumot yozilishi shart")
    private String description;
    @NotBlank(message = "Mahsulot categorysai yozilishi shart")
    private String category;
    @NotBlank(message = "Mahsulot rasmsiz bolmasligi kere !")
    private String image;
}
