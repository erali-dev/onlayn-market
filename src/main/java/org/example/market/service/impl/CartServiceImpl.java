package org.example.market.service.impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.example.market.entity.Cart;
import org.example.market.entity.Order;
import org.example.market.entity.Product;
import org.example.market.entity.User;
import org.example.market.entity.template.OrderItem;
import org.example.market.enums.OrderStatus;
import org.example.market.exception.UserNotFoundException;
import org.example.market.payload.CartCreateDTO;
import org.example.market.payload.CartItemDto;
import org.example.market.payload.CartResponseDTO;
import org.example.market.repository.*;

import org.example.market.service.CartService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CartServiceImpl implements CartService {
    private final CartItemRepository cartItemRepository;
    private final UserRepository userRepository;

    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;

    @Override
    @Transactional
    public CartResponseDTO addToCart(CartCreateDTO dto) {
        // 1. Avval savatda shu foydalanuvchida shu mahsulot bormi tekshiramiz
        Optional<Cart> existingCart = cartItemRepository.findByUserIdAndProductId(dto.getUserId(), dto.getProductId());

        Cart cart;
        if (existingCart.isPresent()) {
            // Agar bo'lsa, miqdorini oshiramiz
            cart = existingCart.get();
            cart.setQuantity(cart.getQuantity() + dto.getQuantity());
        } else {
            // Agar bo'lmasa, yangi yaratamiz
            User user = userRepository.findById(dto.getUserId()).orElseThrow();
            Product product = productRepository.findById(dto.getProductId()).orElseThrow();
            cart = new Cart();
            cart.setUser(user);
            cart.setProduct(product);
            cart.setQuantity(dto.getQuantity());
        }

        // Omborni tekshirish qismi o'z joyida qoladi...
        Cart savedCart = cartItemRepository.save(cart);
        return toResponseDTO(savedCart);
    }

    @Override
    public List<CartResponseDTO> getUserCart(Long userId) {
        // MUHIM: Bazadan Cart (Entity) qaytishi kerak, DTO emas!
        List<Cart> userCartItems = cartItemRepository.findAllByUserId(userId);

        return userCartItems.stream()
                .map(this::toResponseDTO)
                .toList();
    }

    @Override
    @Transactional
    public void removeFromCart(Long cartItemId) {
        cartItemRepository.deleteById(cartItemId);
    }

    @Override
    @Transactional
    public String checkout(Long userId, List<CartItemDto> items) {
        // 1. Endi bazadan emas, JS dan kelgan 'items' dan foydalanamiz
        if (items == null || items.isEmpty()) {
            throw new IllegalStateException("Savat bo'sh, xarid qilish imkonsiz!");
        }

        // 2. Foydalanuvchini olish
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("Foydalanuvchi topilmadi"));

        BigDecimal totalSum = BigDecimal.ZERO;

        // 3. Avval narxlarni hisoblab, mahsulotlarni tekshirib chiqamiz
        for (CartItemDto itemDto : items) {
            Product product = productRepository.findById(itemDto.getProductId())
                    .orElseThrow(() -> new RuntimeException("Mahsulot topilmadi ID: " + itemDto.getProductId()));

            if (product.getStockQuantity() < itemDto.getQuantity()) {
                throw new RuntimeException("Mahsulot yetmadi: " + product.getName());
            }

            BigDecimal itemTotal = product.getPrice().multiply(BigDecimal.valueOf(itemDto.getQuantity()));
            totalSum = totalSum.add(itemTotal);
        }

        // 4. Balansni tekshirish
        if (user.getBalance() == null) user.setBalance(BigDecimal.ZERO);
        if (user.getBalance().compareTo(totalSum) < 0) {
            throw new RuntimeException("Mablag' yetarli emas. Balans: " + user.getBalance() + ", Kerak: " + totalSum);
        }

        // 5. Buyurtma yaratish
        Order order = new Order();
        order.setUser(user);
        order.setAmount(totalSum);
        order.setOrderStatus(OrderStatus.NEW);
        order = orderRepository.save(order);

        // 6. Omborni kamaytirish va OrderItem yaratish
        for (CartItemDto itemDto : items) {
            Product product = productRepository.findById(itemDto.getProductId()).get();

            product.setStockQuantity(product.getStockQuantity() - itemDto.getQuantity());
            productRepository.save(product);

            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);
            orderItem.setProduct(product);
            orderItem.setQuantity(itemDto.getQuantity());
            orderItem.setPriceAtPurchase(product.getPrice());
            orderItemRepository.save(orderItem);
        }

        // 7. Balansni kamaytirish
        user.setBalance(user.getBalance().subtract(totalSum));
        userRepository.save(user);

        // Agar bazada savat bo'lsa tozalaymiz (agar yo'q bo'lsa xato bermaydi)
        cartItemRepository.deleteAllByUserId(userId);

        return "Xarid muvaffaqiyatli! Jami: " + totalSum + " UZS";
    }



    private CartResponseDTO toResponseDTO(Cart cart) {
        CartResponseDTO dto = new CartResponseDTO();
        dto.setId(cart.getId());
        dto.setUserId(cart.getUser().getId());
        dto.setProductName(cart.getProduct().getName());
        dto.setPrice(cart.getProduct().getPrice());
        dto.setQuantity(cart.getQuantity());
        dto.setTotalPrice(cart.getProduct().getPrice().multiply(BigDecimal.valueOf(cart.getQuantity())));
        return dto;
    }
}