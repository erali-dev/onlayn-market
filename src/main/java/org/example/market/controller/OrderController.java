package org.example.market.controller;

import com.fasterxml.jackson.databind.introspect.WithMember;
import lombok.RequiredArgsConstructor;
import org.example.market.payload.CartItemDto;
import org.example.market.payload.OrderHistoryDTO;
import org.example.market.payload.OrderStatisticsDTO;
import org.example.market.service.OrderService;
import org.example.market.service.impl.CartServiceImpl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/auth/order")
@RequiredArgsConstructor
public class OrderController {

    private final CartServiceImpl cartService;
    private final OrderService orderService;

    @PostMapping("/checkout/{userId}")
    public ResponseEntity<String> checkout( @PathVariable Long userId , @RequestBody List<CartItemDto> items) {
        String result = cartService.checkout(userId, items);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/stats")
    public ResponseEntity<OrderStatisticsDTO> getStats(@RequestParam(defaultValue = "1") int days) {
        return ResponseEntity.ok(orderService.getStatisticsByDays(days));
    }


    @GetMapping("/history")
    public ResponseEntity<List<OrderHistoryDTO>> getUserOrderHistory(@RequestParam Long userId) {
        List<OrderHistoryDTO> history = orderService.getUserHistory(userId);
        return ResponseEntity.ok(history);
    }
}
