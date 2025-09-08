# Order Management API Documentation

This document describes the REST API endpoints for managing orders in the WMS system with Supabase database integration.

## Base URL
```
/api/wms/orders
```

## Endpoints

### 1. Create Order
**POST** `/api/wms/orders`

Creates a new order in the Supabase database.

**Request Body:**
```json
{
  "orderId": "ORD-001",
  "customerId": "CUST-001",
  "status": "PENDING",
  "totalAmount": 99.99,
  "currency": "USD",
  "shippingAddress": "123 Main St, City, State 12345",
  "billingAddress": "123 Main St, City, State 12345",
  "paymentMethod": "CREDIT_CARD",
  "priority": "HIGH",
  "expectedDeliveryDate": "2025-09-11T10:30:00",
  "notes": "Special delivery instructions"
}
```

**Response:** 201 Created
```json
{
  "id": 1,
  "orderId": "ORD-001",
  "customerId": "CUST-001",
  "status": "PENDING",
  "totalAmount": 99.99,
  "currency": "USD",
  "shippingAddress": "123 Main St, City, State 12345",
  "billingAddress": "123 Main St, City, State 12345",
  "paymentMethod": "CREDIT_CARD",
  "priority": "HIGH",
  "expectedDeliveryDate": "2025-09-11T10:30:00",
  "actualDeliveryDate": null,
  "notes": "Special delivery instructions",
  "createdAt": "2025-09-08T14:30:00",
  "updatedAt": "2025-09-08T14:30:00"
}
```

### 2. Get Order by ID
**GET** `/api/wms/orders/{orderId}`

Retrieves a specific order by its order ID.

**Response:** 200 OK
```json
{
  "id": 1,
  "orderId": "ORD-001",
  "customerId": "CUST-001",
  "status": "PENDING",
  "totalAmount": 99.99,
  "currency": "USD",
  "shippingAddress": "123 Main St, City, State 12345",
  "billingAddress": "123 Main St, City, State 12345",
  "paymentMethod": "CREDIT_CARD",
  "priority": "HIGH",
  "expectedDeliveryDate": "2025-09-11T10:30:00",
  "actualDeliveryDate": null,
  "notes": "Special delivery instructions",
  "createdAt": "2025-09-08T14:30:00",
  "updatedAt": "2025-09-08T14:30:00"
}
```

### 3. Get Orders by Customer
**GET** `/api/wms/orders/customer/{customerId}`

Retrieves all orders for a specific customer.

**Response:** 200 OK
```json
[
  {
    "id": 1,
    "orderId": "ORD-001",
    "customerId": "CUST-001",
    "status": "PENDING",
    ...
  },
  {
    "id": 2,
    "orderId": "ORD-002",
    "customerId": "CUST-001",
    "status": "SHIPPED",
    ...
  }
]
```

### 4. Get Orders by Status
**GET** `/api/wms/orders/status/{status}`

Retrieves all orders with a specific status.

**Query Parameters:**
- `ignoreCase` (boolean, optional): If true, performs case-insensitive search. Default: false

**Example:**
```
GET /api/wms/orders/status/PENDING?ignoreCase=true
```

**Response:** 200 OK
```json
[
  {
    "id": 1,
    "orderId": "ORD-001",
    "customerId": "CUST-001",
    "status": "PENDING",
    ...
  }
]
```

### 5. Update Order Status
**PUT** `/api/wms/orders/{orderId}/status`

Updates the status of an order.

**Query Parameters:**
- `status` (string, required): New status value
- `notes` (string, optional): Additional notes about the status change

**Example:**
```
PUT /api/wms/orders/ORD-001/status?status=SHIPPED&notes=Shipped via FedEx
```

**Response:** 200 OK
```json
{
  "id": 1,
  "orderId": "ORD-001",
  "customerId": "CUST-001",
  "status": "SHIPPED",
  "notes": "Shipped via FedEx",
  "updatedAt": "2025-09-08T15:30:00",
  ...
}
```

### 6. Update Complete Order
**PUT** `/api/wms/orders/{orderId}`

Updates multiple fields of an order.

**Request Body:**
```json
{
  "status": "PROCESSING",
  "shippingAddress": "456 Oak Ave, New City, State 67890",
  "expectedDeliveryDate": "2025-09-12T10:30:00",
  "notes": "Updated delivery address",
  "priority": "URGENT"
}
```

**Response:** 200 OK
```json
{
  "id": 1,
  "orderId": "ORD-001",
  "customerId": "CUST-001",
  "status": "PROCESSING",
  "shippingAddress": "456 Oak Ave, New City, State 67890",
  "expectedDeliveryDate": "2025-09-12T10:30:00",
  "notes": "Updated delivery address",
  "priority": "URGENT",
  "updatedAt": "2025-09-08T16:00:00",
  ...
}
```

### 7. Mark Order as Delivered
**PUT** `/api/wms/orders/{orderId}/deliver`

Marks an order as delivered and sets the actual delivery date.

**Query Parameters:**
- `deliveryNotes` (string, optional): Notes about the delivery

**Example:**
```
PUT /api/wms/orders/ORD-001/deliver?deliveryNotes=Delivered to front door
```

**Response:** 200 OK
```json
{
  "id": 1,
  "orderId": "ORD-001",
  "customerId": "CUST-001",
  "status": "DELIVERED",
  "actualDeliveryDate": "2025-09-08T16:30:00",
  "notes": "Delivered to front door",
  "updatedAt": "2025-09-08T16:30:00",
  ...
}
```

### 8. Cancel Order
**DELETE** `/api/wms/orders/{orderId}`

Cancels an order (sets status to CANCELLED).

**Query Parameters:**
- `reason` (string, optional): Reason for cancellation. Default: "Manual cancellation"

**Example:**
```
DELETE /api/wms/orders/ORD-001?reason=Customer requested cancellation
```

**Response:** 200 OK
```json
{
  "id": 1,
  "orderId": "ORD-001",
  "customerId": "CUST-001",
  "status": "CANCELLED",
  "notes": "Cancellation reason: Customer requested cancellation",
  "updatedAt": "2025-09-08T17:00:00",
  ...
}
```

### 9. Get Pending Orders
**GET** `/api/wms/orders/pending`

Retrieves all orders that have not been delivered yet.

**Response:** 200 OK
```json
[
  {
    "id": 1,
    "orderId": "ORD-001",
    "status": "PENDING",
    "actualDeliveryDate": null,
    ...
  }
]
```

### 10. Get Delivered Orders
**GET** `/api/wms/orders/delivered`

Retrieves all delivered orders.

**Response:** 200 OK
```json
[
  {
    "id": 2,
    "orderId": "ORD-002",
    "status": "DELIVERED",
    "actualDeliveryDate": "2025-09-08T16:30:00",
    ...
  }
]
```

### 11. Get Orders by Date Range
**GET** `/api/wms/orders/date-range`

Retrieves orders created within a specific date range.

**Query Parameters:**
- `startDate` (ISO datetime, required): Start of date range
- `endDate` (ISO datetime, required): End of date range

**Example:**
```
GET /api/wms/orders/date-range?startDate=2025-09-01T00:00:00&endDate=2025-09-08T23:59:59
```

**Response:** 200 OK
```json
[
  {
    "id": 1,
    "orderId": "ORD-001",
    "createdAt": "2025-09-08T14:30:00",
    ...
  }
]
```

### 12. Get Order Statistics
**GET** `/api/wms/orders/statistics`

Retrieves order count statistics grouped by status.

**Response:** 200 OK
```json
{
  "PENDING": 5,
  "PROCESSING": 3,
  "SHIPPED": 7,
  "DELIVERED": 12,
  "CANCELLED": 2
}
```

### 13. Search Orders
**GET** `/api/wms/orders/search`

Search orders using multiple criteria.

**Query Parameters:**
- `customerId` (string, optional): Filter by customer ID
- `status` (string, optional): Filter by status
- `startDate` (ISO datetime, optional): Filter by creation date start
- `endDate` (ISO datetime, optional): Filter by creation date end

**Example:**
```
GET /api/wms/orders/search?customerId=CUST-001&status=PENDING
```

**Response:** 200 OK
```json
[
  {
    "id": 1,
    "orderId": "ORD-001",
    "customerId": "CUST-001",
    "status": "PENDING",
    ...
  }
]
```

### 14. Soft Delete Order
**DELETE** `/api/wms/orders/{orderId}/delete`

Soft deletes an order by changing its status to "DELETED".

**Response:** 200 OK
```
"Order deleted successfully"
```

## Common Status Values

The varchar status column can contain any string value, but common statuses include:

- `PENDING` - Order received but not yet processed
- `PROCESSING` - Order is being processed
- `PICKED` - Items have been picked from inventory
- `PACKED` - Order has been packed
- `SHIPPED` - Order has been shipped
- `DELIVERED` - Order has been delivered
- `CANCELLED` - Order has been cancelled
- `RETURNED` - Order has been returned
- `FAILED` - Order processing failed
- `DELETED` - Order has been soft deleted

## Error Responses

### 404 Not Found
```json
{
  "timestamp": "2025-09-08T17:30:00",
  "status": 404,
  "error": "Not Found",
  "message": "Order not found: ORD-999",
  "path": "/api/wms/orders/ORD-999"
}
```

### 400 Bad Request
```json
{
  "timestamp": "2025-09-08T17:30:00",
  "status": 400,
  "error": "Bad Request",
  "message": "Cannot cancel delivered order: ORD-001",
  "path": "/api/wms/orders/ORD-001"
}
```

### 500 Internal Server Error
```json
{
  "timestamp": "2025-09-08T17:30:00",
  "status": 500,
  "error": "Internal Server Error",
  "message": "Database connection failed",
  "path": "/api/wms/orders"
}
```

## Database Configuration for Supabase

Ensure your `application.yml` contains the correct Supabase connection details:

```yaml
spring:
  datasource:
    url: jdbc:postgresql://db.xxx.supabase.co:5432/postgres?sslmode=require
    username: your_supabase_username
    password: your_supabase_password
    driver-class-name: org.postgresql.Driver
  jpa:
    hibernate:
      ddl-auto: update
    properties:
      hibernate:
        dialect: org.hibernate.dialect.PostgreSQLDialect
```

## Environment Variables

Set these environment variables for Supabase connection:

- `POSTGRES_HOST` - Your Supabase database host (e.g., db.xxx.supabase.co)
- `POSTGRES_PORT` - Database port (default: 5432)
- `POSTGRES_DB` - Database name (default: postgres)
- `POSTGRES_USER` - Your Supabase username
- `POSTGRES_PASSWORD` - Your Supabase password
