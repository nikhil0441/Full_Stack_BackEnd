package com.example.repository;

import com.example.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUsername(String username);
    boolean existsByUsernameAndItemsProductId(String username, Long productId);

    @Query("SELECT SUM(o.totalAmount) FROM Order o")
    Double getTotalProfit();
}
