package com.obms.repository;

import com.obms.model.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {
    List<CartItem> findByUserUsername(String username);
    Optional<CartItem> findByUserUsernameAndBookId(String username, Long bookId);
    Optional<CartItem> findByIdAndUserUsername(Long id, String username);
    void deleteByUserUsername(String username);
}
