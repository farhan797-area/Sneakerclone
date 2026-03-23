package com.nike.nikesneakers.Repository;

import com.nike.nikesneakers.entity.Cart;
import com.nike.nikesneakers.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CartRepository extends JpaRepository<Cart, Long> {
    Optional<Cart> findByUser(User user);
    Optional<Cart> findByUserId(Long userId);
}
