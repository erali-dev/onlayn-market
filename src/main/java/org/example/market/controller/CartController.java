package org.example.market.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.market.payload.CartCreateDTO;
import org.example.market.payload.CartItemDto;
import org.example.market.payload.CartResponseDTO;
import org.example.market.service.CartService;
import org.example.market.service.OrderService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/auth/cart")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;
    private final OrderService orderService;


    @PostMapping("/add")
    public ResponseEntity<CartResponseDTO> addToCart(@Valid @RequestBody CartCreateDTO cartCreateDTO) {
        CartResponseDTO result = cartService.addToCart(cartCreateDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(result);
    }


    @PostMapping("/checkout/{userId}")
    public ResponseEntity<String> checkout(@PathVariable Long userId, @RequestBody List<CartItemDto> items) {
        // Endi metod 'items'ni JS dan qabul qiladi va bazadan qidirmaydi
        String result = cartService.checkout(userId, items);
        return ResponseEntity.ok(result);
    }


}