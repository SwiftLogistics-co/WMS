package com.swiftlogistics.wms.service;

import com.swiftlogistics.wms.exception.OrderNotFoundException;
import com.swiftlogistics.wms.model.Order;
import com.swiftlogistics.wms.model.OrderStatus;
import com.swiftlogistics.wms.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Service for order operations matching Supabase structure.
 * Handles: order intake, tracking, status updates, and management.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;

    /**
     * Create a new order.
     */
    @Transactional
    public Order createOrder(Order order) {
        log.info("Creating new order for client: {}", order.getClientId());
        
        // Set default status if not provided
        if (order.getStatus() == null) {
            order.setStatus(OrderStatus.PENDING);
        }
        
        Order savedOrder = orderRepository.save(order);
        log.info("Order created successfully with ID: {}", savedOrder.getId());
        return savedOrder;
    }

    /**
     * Get order by ID.
     */
    public Order getOrderById(Long id) {
        log.debug("Retrieving order by ID: {}", id);
        return orderRepository.findById(id)
                .orElseThrow(() -> new OrderNotFoundException("Order not found with ID: " + id));
    }

    /**
     * Update order status.
     */
    @Transactional
    public Order updateOrderStatus(Long orderId, OrderStatus status) {
        log.info("Updating order {} status to: {}", orderId, status);
        
        Order order = getOrderById(orderId);
        OrderStatus oldStatus = order.getStatus();
        
        order.setStatus(status);
        Order updatedOrder = orderRepository.save(order);
        
        log.info("Order {} status updated from {} to {}", orderId, oldStatus, status);
        return updatedOrder;
    }

    /**
     * Update order details.
     */
    @Transactional
    public Order updateOrder(Long orderId, Order orderUpdate) {
        log.info("Updating order: {}", orderId);
        
        Order existingOrder = getOrderById(orderId);
        
        // Update fields if provided
        if (orderUpdate.getClientId() != null) {
            existingOrder.setClientId(orderUpdate.getClientId());
        }
        if (orderUpdate.getRouteId() != null) {
            existingOrder.setRouteId(orderUpdate.getRouteId());
        }
        if (orderUpdate.getProduct() != null) {
            existingOrder.setProduct(orderUpdate.getProduct());
        }
        if (orderUpdate.getQuantity() != null) {
            existingOrder.setQuantity(orderUpdate.getQuantity());
        }
        if (orderUpdate.getStatus() != null) {
            existingOrder.setStatus(orderUpdate.getStatus());
        }
        if (orderUpdate.getAddress() != null) {
            existingOrder.setAddress(orderUpdate.getAddress());
        }
        
        Order updatedOrder = orderRepository.save(existingOrder);
        log.info("Order {} updated successfully", orderId);
        return updatedOrder;
    }

    /**
     * Get orders by client ID.
     */
    public List<Order> getOrdersByClientId(String clientId) {
        log.debug("Retrieving orders for client: {}", clientId);
        return orderRepository.findByClientId(clientId);
    }

    /**
     * Get orders by route ID.
     */
    public List<Order> getOrdersByRouteId(String routeId) {
        log.debug("Retrieving orders for route: {}", routeId);
        return orderRepository.findByRouteId(routeId);
    }

    /**
     * Get orders by status.
     */
    public List<Order> getOrdersByStatus(OrderStatus status) {
        log.debug("Retrieving orders with status: {}", status);
        return orderRepository.findByStatus(status);
    }

    /**
     * Get orders by client and status.
     */
    public List<Order> getOrdersByClientAndStatus(String clientId, OrderStatus status) {
        log.debug("Retrieving orders for client {} with status: {}", clientId, status);
        return orderRepository.findByClientIdAndStatus(clientId, status);
    }

    /**
     * Get orders by route and status.
     */
    public List<Order> getOrdersByRouteAndStatus(String routeId, OrderStatus status) {
        log.debug("Retrieving orders for route {} with status: {}", routeId, status);
        return orderRepository.findByRouteIdAndStatus(routeId, status);
    }

    /**
     * Search orders by product.
     */
    public List<Order> searchOrdersByProduct(String product) {
        log.debug("Searching orders by product: {}", product);
        return orderRepository.findByProductContainingIgnoreCase(product);
    }

    /**
     * Get all orders.
     */
    public List<Order> getAllOrders() {
        log.debug("Retrieving all orders");
        return orderRepository.findAll();
    }

    /**
     * Delete order by ID.
     */
    @Transactional
    public void deleteOrder(Long orderId) {
        log.info("Deleting order: {}", orderId);
        
        if (!orderRepository.existsById(orderId)) {
            throw new OrderNotFoundException("Order not found with ID: " + orderId);
        }
        
        orderRepository.deleteById(orderId);
        log.info("Order {} deleted successfully", orderId);
    }

    /**
     * Count orders by status.
     */
    public long countOrdersByStatus(OrderStatus status) {
        return orderRepository.countByStatus(status);
    }
}
