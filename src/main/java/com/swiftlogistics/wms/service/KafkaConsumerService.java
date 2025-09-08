package com.swiftlogistics.wms.service;

import com.swiftlogistics.wms.dto.OrderDto;
import com.swiftlogistics.wms.model.Order;
import com.swiftlogistics.wms.model.OrderStatus;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Service;

/**
 * Service for consuming messages from Kafka topics.
 * Handles incoming orders and other events from the ESB.
 * Only enabled when Kafka is not explicitly disabled.
 */
@Slf4j
@Service
@RequiredArgsConstructor
@ConditionalOnProperty(name = "spring.kafka.enabled", havingValue = "true", matchIfMissing = true)
public class KafkaConsumerService {

    private final OrderService orderService;

    /**
     * Consume new order messages from the orders topic.
     */
    @KafkaListener(topics = "${wms.kafka.topics.orders:orders}", 
                   groupId = "${spring.kafka.consumer.group-id}")
    public void consumeOrder(@Payload OrderDto orderDto,
                            @Header(KafkaHeaders.RECEIVED_TOPIC) String topic,
                            @Header(KafkaHeaders.RECEIVED_PARTITION) int partition,
                            @Header(KafkaHeaders.OFFSET) long offset,
                            Acknowledgment acknowledgment) {
        
        log.info("Received order from Kafka - Topic: {}, Partition: {}, Offset: {}, Order ID: {}",
                topic, partition, offset, orderDto.getOrderId());
        
        try {
            // Validate order data
            if (orderDto.getOrderId() == null) {
                log.error("Invalid order received - missing order ID: {}", orderDto);
                acknowledgment.acknowledge();
                return;
            }
            
            // Process the order - convert DTO to entity with new Supabase structure
            Order order = Order.builder()
                    .clientId(orderDto.getCustomerId())
                    .routeId(orderDto.getRouteId())
                    .product(orderDto.getProduct())
                    .quantity(orderDto.getQuantity() != null ? orderDto.getQuantity() : 1)
                    .address(orderDto.getDestination())
                    .status(OrderStatus.PENDING) // Default status for new orders
                    .build();
                    
            try {
                Order processedOrder = orderService.createOrder(order);
                log.info("Successfully processed order: {}", processedOrder.getId());
                acknowledgment.acknowledge();
            } catch (Exception ex) {
                log.error("Failed to process order: {}", orderDto.getOrderId(), ex);
                acknowledgment.acknowledge();
            }
                    
        } catch (Exception e) {
            log.error("Error processing order message: {}", orderDto.getOrderId(), e);
            acknowledgment.acknowledge();
        }
    }

    /**
     * Consume package update messages.
     */
    @KafkaListener(topics = "${wms.kafka.topics.package-updates:package-updates}", 
                   groupId = "${spring.kafka.consumer.group-id}")
    public void consumePackageUpdate(@Payload String updateMessage,
                                    @Header(KafkaHeaders.RECEIVED_TOPIC) String topic,
                                    @Header(KafkaHeaders.RECEIVED_PARTITION) int partition,
                                    @Header(KafkaHeaders.OFFSET) long offset,
                                    Acknowledgment acknowledgment) {
        
        log.info("Received package update from Kafka - Topic: {}, Partition: {}, Offset: {}, Message: {}",
                topic, partition, offset, updateMessage);
        
        try {
            // Process package update
            // This is a placeholder for package update logic
            // In a real system, you would parse the message and update accordingly
            
            log.info("Successfully processed package update: {}", updateMessage);
            acknowledgment.acknowledge();
            
        } catch (Exception e) {
            log.error("Error processing package update message: {}", updateMessage, e);
            acknowledgment.acknowledge();
        }
    }

    /**
     * Consume order cancellation messages.
     */
    @KafkaListener(topics = "${wms.kafka.topics.order-cancellations:order-cancellations}", 
                   groupId = "${spring.kafka.consumer.group-id}")
    public void consumeOrderCancellation(@Payload String cancellationMessage,
                                        @Header(KafkaHeaders.RECEIVED_TOPIC) String topic,
                                        @Header(KafkaHeaders.RECEIVED_PARTITION) int partition,
                                        @Header(KafkaHeaders.OFFSET) long offset,
                                        Acknowledgment acknowledgment) {
        
        log.info("Received order cancellation from Kafka - Topic: {}, Partition: {}, Offset: {}, Message: {}",
                topic, partition, offset, cancellationMessage);
        
        try {
            // Parse cancellation message
            // Expected format: "orderId:reason" or JSON
            String[] parts = cancellationMessage.split(":", 2);
            if (parts.length >= 1) {
                try {
                    Long orderId = Long.parseLong(parts[0]);
                    
                    // Update order status to cancelled (using RETURN as closest enum equivalent)
                    orderService.updateOrderStatus(orderId, OrderStatus.RETURN);
                    log.info("Successfully processed order cancellation for order ID: {}", orderId);
                } catch (NumberFormatException e) {
                    log.error("Invalid order ID format in cancellation message: {}", parts[0]);
                }
            } else {
                log.warn("Invalid cancellation message format: {}", cancellationMessage);
            }
            
            acknowledgment.acknowledge();
            
        } catch (Exception e) {
            log.error("Error processing order cancellation message: {}", cancellationMessage, e);
            acknowledgment.acknowledge();
        }
    }

    /**
     * Consume external warehouse status updates.
     * This could be used for receiving status updates from external systems.
     */
    @KafkaListener(topics = "${wms.kafka.topics.external-status:external-status}", 
                   groupId = "${spring.kafka.consumer.group-id}")
    public void consumeExternalStatus(@Payload String statusMessage,
                                     @Header(KafkaHeaders.RECEIVED_TOPIC) String topic,
                                     @Header(KafkaHeaders.RECEIVED_PARTITION) int partition,
                                     @Header(KafkaHeaders.OFFSET) long offset,
                                     Acknowledgment acknowledgment) {
        
        log.info("Received external status update from Kafka - Topic: {}, Partition: {}, Offset: {}, Message: {}",
                topic, partition, offset, statusMessage);
        
        try {
            // Process external status update
            // This is a placeholder for external status update logic
            // You would implement specific logic based on your external system requirements
            
            log.info("Successfully processed external status update: {}", statusMessage);
            acknowledgment.acknowledge();
            
        } catch (Exception e) {
            log.error("Error processing external status message: {}", statusMessage, e);
            acknowledgment.acknowledge();
        }
    }
}
