package com.swiftlogistics.wms.repository;

import com.swiftlogistics.wms.model.Order;
import com.swiftlogistics.wms.model.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository interface for order operations.
 * Supports order management with the new Supabase structure.
 */
@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    /**
     * Find orders by client ID.
     */
    List<Order> findByClientId(Integer clientId);

    /**
     * Find orders by route ID.
     */
    List<Order> findByRouteId(Integer routeId);

    /**
     * Find orders by status.
     */
    List<Order> findByStatus(OrderStatus status);

    /**
     * Find orders by client ID and status.
     */
    List<Order> findByClientIdAndStatus(Integer clientId, OrderStatus status);

    /**
     * Find orders by route ID and status.
     */
    List<Order> findByRouteIdAndStatus(Integer routeId, OrderStatus status);

    /**
     * Count orders by status.
     */
    long countByStatus(OrderStatus status);

    /**
     * Find orders by product containing text (case insensitive).
     */
    List<Order> findByProductContainingIgnoreCase(String product);
}
