package com.swiftlogistics.wms.model;

/**
 * Enumeration representing the various states an order can be in during its lifecycle
 * in the warehouse management system.
 */
public enum OrderStatus {
    /**
     * Order has been placed but not yet processed
     */
    PENDING,
    
    /**
     * Order has been loaded and is ready for dispatch/delivery
     */
    LOAD,
    
    /**
     * Order has been returned to the warehouse
     */
    RETURN,
    
    /**
     * Order has been completed successfully
     */
    FINISHED
}
