package org.example.market.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import org.example.market.entity.template.AbsLongUserAuditEntity;
import org.example.market.utils.TableNameConstants;

import static org.example.market.utils.ColumnNameConstants.STOCK_QUANTITY;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Builder
@Table(name = TableNameConstants.CART)
public class Cart extends AbsLongUserAuditEntity {

    @ManyToOne
    @JoinColumn(name = "user_id")
    @JsonIgnore
    private User user;

    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;
    @Column(name = STOCK_QUANTITY)
    private Integer quantity;


}
