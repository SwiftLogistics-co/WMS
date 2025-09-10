package com.swiftlogistics.wms.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * JPA Entity representing an order in the WMS.
 * Maps to the Supabase orders table structure.
 */
@Entity
@Table(name = "orders")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Client identifier
     */
    @Column(name = "client_id", nullable = false)
    private Integer clientId;

    /**
     * Route identifier for delivery
     */
    @Column(name = "route_id")
    private Integer routeId;

    /**
     * Product information/description
     */
    @Column(name = "product", nullable = false)
    private String product;

    /**
     * Quantity of the product
     */
    @Column(name = "quantity", nullable = false)
    private Integer quantity;

    /**
     * Current order status using enum
     */
    @Column(name = "status", nullable = false)
    private String status;

    /**
     * Delivery address
     */
    @Column(name = "address", columnDefinition = "TEXT")
    private String address;

    /**
     * Timestamp when the order was created
     */
    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;


    @PrePersist
    protected void onCreate() {
        if (createdAt == null) {
            createdAt = LocalDateTime.now();
        }

    }
}
