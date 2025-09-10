package com.swiftlogistics.wms.controller;

import com.swiftlogistics.wms.model.Order;
import com.swiftlogistics.wms.model.OrderStatus;
import com.swiftlogistics.wms.service.OrderService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

/**
 * REST controller for order operations matching Supabase structure.
 * Handles: order creation, tracking, status updates, and management.
 */
@Slf4j
@RestController
@RequestMapping("/api/wms/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    /**
     * Create a new order.
     */
    @PostMapping
    public ResponseEntity<Order> createOrder(@Valid @RequestBody Order order) {
        Order createdOrder = orderService.createOrder(order);
        log.info("Order created successfully: {}", createdOrder.getId());
        return ResponseEntity.status(HttpStatus.CREATED).body(createdOrder);
    }

    /**
     * Get order by ID.
     */
    @GetMapping("/{id}")
    public ResponseEntity<Order> getOrderById(@PathVariable Long id) {
        Order order = orderService.getOrderById(id);
        return ResponseEntity.ok(order);
    }

    /**
     * Update order status.
     */
    @PutMapping("/{id}/{status}")
    public ResponseEntity<Order> updateOrderStatus(
            @PathVariable Long id,
            @PathVariable String status) {
        Order updatedOrder = orderService.updateOrderStatus(id, status);
        log.info("Order status updated: {} -> {}", id, status);
        return ResponseEntity.ok(updatedOrder);
    }


    /**
     * Update order details.
     */
    @PutMapping("/{id}")
    public ResponseEntity<Order> updateOrder(
            @PathVariable Long id,
            @Valid @RequestBody Order orderUpdate) {
        Order updatedOrder = orderService.updateOrder(id, orderUpdate);
        log.info("Order updated: {}", id);
        return ResponseEntity.ok(updatedOrder);
    }

    /**
     * Get orders by client ID.
     */
    @GetMapping("/client/{clientId}")
    public ResponseEntity<List<Order>> getOrdersByClientId(@PathVariable Integer clientId) {
        List<Order> orders = orderService.getOrdersByClientId(clientId);
        return ResponseEntity.ok(orders);
    }

    /**
     * Get orders by route ID.
     */
    @GetMapping("/route/{routeId}")
    public ResponseEntity<List<Order>> getOrdersByRouteId(@PathVariable Integer routeId) {
        List<Order> orders = orderService.getOrdersByRouteId(routeId);
        return ResponseEntity.ok(orders);
    }

    /**
     * Get orders by status.
     */
    @GetMapping("/status/{status}")
    public ResponseEntity<List<Order>> getOrdersByStatus(@PathVariable OrderStatus status) {
        List<Order> orders = orderService.getOrdersByStatus(status);
        return ResponseEntity.ok(orders);
    }

    /**
     * Get orders by client and status.
     */
    @GetMapping("/client/{clientId}/status/{status}")
    public ResponseEntity<List<Order>> getOrdersByClientAndStatus(
            @PathVariable Integer clientId,
            @PathVariable OrderStatus status) {
        List<Order> orders = orderService.getOrdersByClientAndStatus(clientId, status);
        return ResponseEntity.ok(orders);
    }

    /**
     * Get orders by route and status.
     */
    @GetMapping("/route/{routeId}/status/{status}")
    public ResponseEntity<List<Order>> getOrdersByRouteAndStatus(
            @PathVariable Integer routeId,
            @PathVariable OrderStatus status) {
        List<Order> orders = orderService.getOrdersByRouteAndStatus(routeId, status);
        return ResponseEntity.ok(orders);
    }

    /**
     * Search orders by product.
     */
    @GetMapping("/search")
    public ResponseEntity<List<Order>> searchOrdersByProduct(@RequestParam String product) {
        List<Order> orders = orderService.searchOrdersByProduct(product);
        return ResponseEntity.ok(orders);
    }

    /**
     * Get all orders.
     */
    @GetMapping
    public ResponseEntity<List<Order>> getAllOrders() {
        List<Order> orders = orderService.getAllOrders();
        return ResponseEntity.ok(orders);
    }

    /**
     * Delete order by ID.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOrder(@PathVariable Long id) {
        orderService.deleteOrder(id);
        log.info("Order deleted: {}", id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Get order count by status.
     */
    @GetMapping("/count/status/{status}")
    public ResponseEntity<Long> countOrdersByStatus(@PathVariable OrderStatus status) {
        long count = orderService.countOrdersByStatus(status);
        return ResponseEntity.ok(count);
    }
}
