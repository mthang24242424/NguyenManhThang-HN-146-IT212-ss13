package com.technova.repository;

import com.technova.model.Order;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface OrderRepository extends JpaRepository<Order, Long> {

    // Customer order history displays items and product names; EntityGraph avoids N+1 on order.items and item.product.
    @EntityGraph(attributePaths = {"items", "items.product"})
    List<Order> findByUserId(Long userId);

    // Order detail response needs user, items and products in one fetch plan.
    @EntityGraph(attributePaths = {"items", "items.product", "user"})
    Optional<Order> findById(Long id);

    // Admin order listing would otherwise trigger extra queries for every order's user and items.
    @EntityGraph(attributePaths = {"items", "items.product", "user"})
    List<Order> findAll();

    // Revenue reports filter orders by date and may inspect relations for reporting extensions.
    @EntityGraph(attributePaths = {"items", "items.product", "user"})
    List<Order> findByOrderDateBetween(LocalDateTime start, LocalDateTime end);

    @EntityGraph(attributePaths = {"items", "items.product", "user"})
    List<Order> findByStatus(com.technova.model.OrderStatus status);
}
