package org.example.market.repository;

import org.example.market.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

   Optional <UserDetails > findByPhone(String phone);
    boolean existsByUsername(String username);
    boolean existsByPhone(String phone);
}