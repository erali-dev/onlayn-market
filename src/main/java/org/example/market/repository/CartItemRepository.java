package org.example.market.repository;

import jakarta.transaction.Transactional;
import jakarta.validation.constraints.NotNull;
import org.example.market.entity.Cart;
import org.example.market.entity.User;
import org.example.market.payload.CartResponseDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

@Repository
public interface CartItemRepository extends JpaRepository<Cart, Long> {



    @Modifying // Bu annotatsiya shart!
    @Transactional // Tranzaksiya ichida ishlashini ta'minlaydi
    @Query("DELETE FROM Cart c WHERE c.user.id = :userId")
    void deleteAllByUserId(@Param("userId") Long userId);
    List<Cart> findAllByUserId(Long userId);

    Optional<Cart> findByUserIdAndProductId(@NotNull(message = "Foydalanuvchi ID-si bo'sh bo'lishi mumkin emas") Long userId, @NotNull(message = "Mahsulot ID-si bo'sh bo'lishi mumkin emas") Long productId);

}