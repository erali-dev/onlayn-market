package org.example.market.payload;

import lombok.*;

import java.math.BigDecimal;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderStatisticsDTO {
    private Long totalOrders;       // Jami buyurtmalar soni
    private BigDecimal totalAmount;  // Jami summa
    private Long totalProducts;
}
