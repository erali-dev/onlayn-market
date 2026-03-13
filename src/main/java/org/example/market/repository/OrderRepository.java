package org.example.market.repository;

import org.example.market.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;


@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    @Query("select count(o) from Order o where o.createdAt >= :startDate")
    Long countOrdersFromDate(@Param("startDate") LocalDateTime startDate);

    // COALESCE ishlatish orqali null bo'lsa 0 qaytarishini ta'minlaymiz
    @Query("select coalesce(sum(o.amount), 0) from Order o where o.createdAt >= :startDate")
    BigDecimal sumRevenueFromDate(@Param("startDate") LocalDateTime startDate);

    @Query("SELECT o FROM Order o LEFT JOIN FETCH o.items WHERE o.user.id = :userId ORDER BY o.createdAt DESC")
    List<Order> findAllByUserIdOrderByCreatedAtDesc(@Param("userId") Long userId);
}