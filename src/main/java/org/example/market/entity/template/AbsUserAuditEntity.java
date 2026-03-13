package org.example.market.entity.template;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.LastModifiedBy;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@MappedSuperclass
public class AbsUserAuditEntity extends AbsDateAuditEntity {
    @CreatedBy
    private Long createdById;
    @LastModifiedBy
    @Column(updatable = false)
    private Long updatedById;
}
