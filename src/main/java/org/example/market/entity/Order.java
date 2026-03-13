package org.example.market.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.example.market.entity.template.AbsLongUserAuditEntity;
import org.example.market.entity.template.OrderItem;
import org.example.market.enums.OrderStatus;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "orders")
public class Order extends AbsLongUserAuditEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    private User user;
    @Column(nullable = false)
    private BigDecimal amount;
    @Enumerated(EnumType.STRING)
    private OrderStatus orderStatus = OrderStatus.NEW;
    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL)
    private List<OrderItem> items;
}
