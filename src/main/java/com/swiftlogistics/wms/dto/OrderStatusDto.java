package com.swiftlogistics.wms.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.validation.constraints.NotBlank;

/**
 * Simple DTO for WMS order status updates.
 * Used for real-time status updates via TCP/IP protocol.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderStatusDto {

    @JsonProperty("order_id")
    @NotBlank(message = "Order ID is required")
    private String orderId;

    @JsonProperty("status")
    @NotBlank(message = "Status is required")
    private String status;

    @JsonProperty("warehouse_location")
    private String warehouseLocation;

    @JsonProperty("vehicle_id")
    private String vehicleId;

    @JsonProperty("notes")
    private String notes;
}
