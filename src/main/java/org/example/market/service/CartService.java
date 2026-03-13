package org.example.market.service;

import jakarta.validation.Valid;

import org.example.market.payload.CartCreateDTO;
import org.example.market.payload.CartItemDto;
import org.example.market.payload.CartResponseDTO;

import java.util.List;

public interface CartService {


    CartResponseDTO addToCart(@Valid CartCreateDTO cartCreateDTO);

    List<CartResponseDTO> getUserCart(Long userId);

    void removeFromCart(Long cartItemId);

    String checkout(Long userId, List<CartItemDto> items);


}
