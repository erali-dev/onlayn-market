package org.example.market.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import lombok.*;
import org.example.market.entity.template.AbsLongUserAuditEntity;
import org.example.market.enums.UserStatus;
import org.example.market.utils.TableNameConstants;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

import static org.example.market.utils.ColumnNameConstants.BALANCE;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
// "user" SQLda band qilingan so'z bo'lishi mumkin, shuning uchun "users" ma'qul
@Table(name = TableNameConstants.USER)
@ToString(exclude = {"carts", "password"}) // Parolni logga chiqarmaslik uchun
public class User extends AbsLongUserAuditEntity implements UserDetails {

    @Column(unique = true, nullable = false)
    private String username;

    @Column(nullable = false)
    private String password;

    // Pul bilan ishlashda precision va scale juda muhim
    @Column(name = BALANCE, nullable = false, precision = 19, scale = 2)
    private BigDecimal balance =  new BigDecimal(500000);

    @Email
    private String email;

    @Column(nullable = false)
    private String phone;

    @Enumerated(EnumType.STRING)
    private UserStatus status = UserStatus.USER;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Cart> carts;


    @Override
    public boolean isAccountNonExpired() {
        return UserDetails.super.isAccountNonExpired();
    }

    @Override
    public boolean isAccountNonLocked() {
        return UserDetails.super.isAccountNonLocked();
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return UserDetails.super.isCredentialsNonExpired();
    }

    @Override
    public boolean isEnabled() {
        return UserDetails.super.isEnabled();
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        // Statusni Role sifatida qaytarish (masalan: ROLE_USER)
        return Collections.singletonList(new SimpleGrantedAuthority("ROLE_" + status.name()));
    }

    @Override
    public String getUsername() {
        return this.phone; // Login telefon raqam orqali bo'layotgani uchun
    }
}