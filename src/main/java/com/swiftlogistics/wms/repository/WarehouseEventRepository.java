package com.swiftlogistics.wms.repository;

/**
 * Repository interface for managing WarehouseEvent entities.
 * DISABLED - WarehouseEvent is no longer a JPA entity.
 * 
 * This repository has been commented out because the WarehouseEvent model
 * is no longer persisted to the database to simplify the application.
 */

// All WarehouseEvent repository functionality has been disabled
// to prevent database table creation issues

/*
import com.swiftlogistics.wms.model.EventType;
import com.swiftlogistics.wms.model.WarehouseEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface WarehouseEventRepository extends JpaRepository<WarehouseEvent, Long> {
    List<WarehouseEvent> findByTrackingId(String trackingId);
    List<WarehouseEvent> findByOrderId(String orderId);
    List<WarehouseEvent> findByEventType(EventType eventType);
    List<WarehouseEvent> findByLocation(String location);
    long countByEventType(EventType eventType);
}
*/
