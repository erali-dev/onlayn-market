package org.example.market.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Index;
import jakarta.persistence.Table;
import lombok.*;
import org.example.market.entity.template.AbsLongUserAuditEntity;
import org.example.market.utils.ColumnNameConstants;
import org.example.market.utils.TableNameConstants;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;
import org.hibernate.annotations.SoftDelete;
import org.hibernate.annotations.Where;
import org.hibernate.proxy.HibernateProxy;

import java.math.BigDecimal;
import java.util.Objects;

import static org.example.market.utils.ColumnNameConstants.*;
import static org.example.market.utils.TableNameConstants.PRODUCTS;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = TableNameConstants.PRODUCTS ,indexes = {
        @Index(name = "idx_product_price",columnList = "price"),
        @Index(name = "idx_product_category",columnList = "category" )

})
@SQLRestriction("deleted = false")
@SQLDelete(sql = "UPDATE products SET deleted = true WHERE id=?")
public class Product extends AbsLongUserAuditEntity {
    @Column(name = NAME)
    private String name;
    @Column(name = PRICE)
    private BigDecimal price;
    @Column(name = STOCK_QUANTITY)
    private Integer stockQuantity;
    @Column(name = CATEGORY)
    private String category;
    @Column(name = DESCRIPTION)
    private String description;
    @Column(name = IMAGE)
    private String image;

    @Override
    public final boolean equals(Object object) {
        if (this == object) return true;
        if (object == null) return false;
        Class<?> oEffectiveClass = object instanceof HibernateProxy ? ((HibernateProxy) object).getHibernateLazyInitializer().getPersistentClass() : object.getClass();
        Class<?> thisEffectiveClass = this instanceof HibernateProxy ? ((HibernateProxy) this).getHibernateLazyInitializer().getPersistentClass() : this.getClass();
        if (thisEffectiveClass != oEffectiveClass) return false;
        Product product = (Product) object;
        return getId() != null && Objects.equals(getId(), product.getId());
    }

    @Override
    public final int hashCode() {
        return this instanceof HibernateProxy ? ((HibernateProxy) this).getHibernateLazyInitializer().getPersistentClass().hashCode() : getClass().hashCode();
    }
}
