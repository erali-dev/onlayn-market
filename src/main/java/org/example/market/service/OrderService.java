package org.example.market.service;
import org.example.market.payload.OrderItemDTO;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.example.market.entity.Order;
import org.example.market.payload.OrderHistoryDTO;
import org.example.market.payload.OrderStatisticsDTO;
import org.example.market.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;

    public OrderStatisticsDTO getStatisticsByDays(int days) {
        LocalDateTime startDate = LocalDateTime.now().minusDays(days);

        Long totalOrders = orderRepository.countOrdersFromDate(startDate);
        BigDecimal totalAmount = orderRepository.sumRevenueFromDate(startDate);

        return new OrderStatisticsDTO(
                totalOrders !=null ? totalOrders:0L,
                totalAmount !=null ? totalAmount : BigDecimal.ZERO,0L
        );

    }


    @Transactional(readOnly = true)
    public List<OrderHistoryDTO> getUserHistory(Long userId) {
        List<Order> orders = orderRepository.findAllByUserIdOrderByCreatedAtDesc(userId);

        return orders.stream().map(order -> {
            OrderHistoryDTO dto = new OrderHistoryDTO();
            dto.setOrderId(order.getId());
            dto.setDateTime(order.getCreatedAt());
            dto.setAmount(order.getAmount());
            dto.setStatus(order.getOrderStatus().toString());

            // Mahsulotlarni DTO ga o'giramiz
            if (order.getItems() != null) {
                List<OrderItemDTO> itemDTOs = order.getItems().stream().map(item ->
                        new OrderItemDTO(
                                item.getProduct().getName(), // Mahsulot nomi
                                item.getQuantity(),          // Soni
                                item.getPriceAtPurchase()            // Narxi
                        )
                ).toList();
                dto.setItems(itemDTOs);
            }

            return dto;
        }).toList();
    }
}
