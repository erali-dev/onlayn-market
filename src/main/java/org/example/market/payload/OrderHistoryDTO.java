package org.example.market.payload;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.market.entity.template.OrderItem;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderHistoryDTO {
    private Long orderId;
    private LocalDateTime dateTime;
    private BigDecimal amount;
    private String status;
    private List<OrderItemDTO> items;


}
