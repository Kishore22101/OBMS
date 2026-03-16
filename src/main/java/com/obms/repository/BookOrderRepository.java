package com.obms.repository;

import com.obms.model.BookOrder;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BookOrderRepository extends JpaRepository<BookOrder, Long> {
    List<BookOrder> findByUserUsernameOrderByCreatedAtDesc(String username);
    Optional<BookOrder> findByIdAndUserUsername(Long id, String username);
}
