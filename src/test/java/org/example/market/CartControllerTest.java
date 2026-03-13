package org.example.market;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.market.controller.CartController;
import org.example.market.entity.Cart;
import org.example.market.entity.Product;
import org.example.market.entity.User;
import org.example.market.service.CartService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(CartController.class)
public class CartControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private CartService cartService;

    @Autowired
    private ObjectMapper objectMapper;

    //------------- POST: Add To Cart --------------//
//    @Test
//    void addToCartTest() throws Exception {
//        // 1. Jo'natiladigan ma'lumot obyekti
//        Map<String, Object> requestBody = new HashMap<>();
//        requestBody.put("userId", 1L);
//        requestBody.put("productId", 2L);
//        requestBody.put("quantity", 3);
//
//        // 2. MockMvc so'rovi
//        mockMvc.perform(post("/api/cart/add")
//                        .contentType(MediaType.APPLICATION_JSON) // JSON yuboryapmiz deb bildiramiz
//                        .content(objectMapper.writeValueAsString(requestBody))) // Obyektni JSON matniga o'giradi
//                .andExpect(status().isOk())
//                .andExpect(content().string("Mahsulot savatga qo'shildi!"));
//    }
//
//    //------------- GET: User Cart -------------//
//    @Test
//    void getUserCartTest() throws Exception {
//        User user = User.builder().id(1L).userName("Ali").build();
//        Product product = Product.builder().id(10L).productName("Olma").price(new BigDecimal("500")).build();
//
//        Cart cart = Cart.builder()
//                .id(1L)
//                .user(user)
//                .product(product)
//                .quantity(5)
//                .build();
//
//        Mockito.when(cartService.getUserCart(1L)).thenReturn(List.of(cart));
//
//        mockMvc.perform(get("/api/cart/1"))
//                .andExpect(status().isOk())
//                .andExpect(jsonPath("$.length()").value(1))
//                .andExpect(jsonPath("$[0].product.productName").value("Olma"))
//                .andExpect(jsonPath("$[0].quantity").value(5));
//    }
//
//    //------------- DELETE: Remove -------------//
//    @Test
//    void removeCartItemTest() throws Exception {
//        Long cartItemId = 1L;
//        Mockito.doNothing().when(cartService).removeFromCart(cartItemId);
//
//        mockMvc.perform(delete("/api/cart/remove/{cartItemId}", cartItemId))
//                .andExpect(status().isOk())
//                .andExpect(content().string("Mahsulot savatdan olib tashlandi."));
//    }
//
//    //------------- POST: Checkout -------------//
//    @Test
//    void checkoutTest() throws Exception {
//        Long userId = 1L;
//        String successMessage = "Xarid muvaffaqiyatli yakunlandi! Jami: 5000";
//
//        Mockito.when(cartService.checkout(userId)).thenReturn(successMessage);
//
//        mockMvc.perform(post("/api/cart/checkout/{userId}", userId))
//                .andExpect(status().isOk())
//                .andExpect(content().string(successMessage));
//    }
}