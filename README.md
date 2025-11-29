# Order Management System

A comprehensive Order Management System built with Spring Boot, JPA, and H2 database following best practices and clean architecture.

## 🏗️ Architecture & Package Structure

```
com.example.ordermanagement/
├── OrderManagementApplication.java    # Main application class
├── config/                           # Configuration classes
│   ├── CacheConfig.java             # Cache configuration
│   └── WebConfig.java               # CORS and web configuration
├── controller/                       # REST controllers
│   ├── AnalyticsController.java     # Analytics endpoints
│   ├── CustomerController.java      # Customer management
│   ├── OrderController.java         # Order operations
│   └── ProductController.java       # Product management
├── dto/                             # Data Transfer Objects
│   ├── OrderRequest.java           # Order creation/update DTO
│   └── OrderResponse.java          # Order response DTO
├── entity/                          # JPA entities
│   ├── BaseEntity.java             # Base entity with common fields
│   ├── Customer.java               # Customer entity
│   ├── Order.java                  # Order entity
│   ├── OrderHistory.java           # Audit trail entity
│   └── Product.java                # Product entity
├── enums/                           # Enumerations
│   └── OrderStatus.java            # Order status enum
├── exception/                       # Exception handling
│   ├── ErrorResponse.java          # Standardized error response
│   └── GlobalExceptionHandler.java # Global exception handler
├── repository/                      # Data access layer
│   ├── CustomerRepository.java     # Customer data access
│   ├── OrderHistoryRepository.java # Audit data access
│   ├── OrderRepository.java        # Order data access
│   └── ProductRepository.java      # Product data access
└── service/                         # Business logic layer
    ├── AnalyticsService.java       # Analytics and reporting
    ├── CustomerService.java        # Customer business logic
    ├── OrderService.java           # Order business logic
    └── ProductService.java         # Product business logic
```

## 🚀 Features

### Core Features
- **CRUD Operations**: Complete order lifecycle management
- **Validation**: Input validation with Bean Validation
- **Exception Handling**: Centralized error management
- **Pagination & Sorting**: Efficient data retrieval
- **Caching**: Performance optimization for analytics

### Business Features
- **Customer Management**: Registration, loyalty points, order history
- **Inventory Management**: Stock tracking, low stock alerts
- **Order Workflow**: Status transitions with business rules
- **Analytics**: Revenue tracking, sales reports, top products
- **Audit Trail**: Complete order history logging

### Technical Features
- **DTO Pattern**: Separation of API and domain models
- **Transaction Management**: ACID compliance
- **CORS Support**: Cross-origin resource sharing
- **Clean Architecture**: Layered architecture with separation of concerns

## 📋 API Endpoints

### Orders
```http
POST   /api/orders                     # Create order
GET    /api/orders                     # Get orders (paginated)
GET    /api/orders/{id}                # Get order by ID
PUT    /api/orders/{id}                # Update order
DELETE /api/orders/{id}                # Delete order
PATCH  /api/orders/{id}/status         # Update status
GET    /api/orders/status/{status}     # Filter by status
```

### Customers
```http
POST   /api/customers                  # Create customer
GET    /api/customers                  # Get customers (paginated)
GET    /api/customers/{id}             # Get customer by ID
PUT    /api/customers/{id}             # Update customer
DELETE /api/customers/{id}             # Delete customer
GET    /api/customers/search           # Search customers
PATCH  /api/customers/{id}/loyalty     # Add loyalty points
```

### Products
```http
POST   /api/products                   # Create product
GET    /api/products                   # Get products (paginated)
GET    /api/products/{id}              # Get product by ID
PUT    /api/products/{id}              # Update product
DELETE /api/products/{id}              # Delete product
GET    /api/products/search            # Search products
GET    /api/products/low-stock         # Get low stock products
PATCH  /api/products/{id}/stock        # Update stock
```

### Analytics
```http
GET    /api/analytics/statistics       # Order statistics
GET    /api/analytics/top-products     # Top-selling products
GET    /api/analytics/daily-sales      # Daily sales report
GET    /api/analytics/status-distribution # Status distribution
```

## 🛠️ Usage Examples

### Create Order
```json
POST /api/orders
{
  "productName": "Laptop",
  "quantity": 2,
  "price": 999.99,
  "customerId": 1,
  "productId": 1
}
```

### Response
```json
{
  "id": 1,
  "productName": "Laptop",
  "quantity": 2,
  "price": 999.99,
  "status": "PENDING",
  "totalAmount": 1999.98,
  "createdAt": "2024-01-15T10:30:00",
  "customerName": "John Doe",
  "productDetails": "Gaming Laptop"
}
```

### Get Orders with Pagination
```http
GET /api/orders?page=0&size=10&sortBy=createdAt&sortDir=desc
```

### Update Order Status
```http
PATCH /api/orders/1/status?status=CONFIRMED
```

## 🏃‍♂️ Running the Application

### Prerequisites
- Java 17 or higher
- Maven 3.6 or higher

### Steps
```bash
# Clone the repository
git clone <repository-url>

# Navigate to project directory
cd OrderManagementSystem

# Run the application
mvn spring-boot:run
```

### Access Points
- **Application**: http://localhost:8080
- **H2 Console**: http://localhost:8080/h2-console
- **API Documentation**: Available through REST endpoints

### Database Configuration
- **Database**: H2 (in-memory)
- **Username**: sa
- **Password**: (empty)
- **JDBC URL**: jdbc:h2:mem:ordermanagement

## 🔄 Order Status Workflow

```
PENDING → CONFIRMED → SHIPPED → DELIVERED
    ↓         ↓
CANCELLED  CANCELLED
```

## 📊 Business Rules

- Orders can only transition through valid status sequences
- Stock is automatically reserved when orders are created
- Loyalty points are awarded (1 point per $10 spent)
- Input validation ensures data integrity
- Audit trail tracks all order changes

## 🎯 Best Practices Implemented

1. **Clean Architecture**: Separation of concerns with layered architecture
2. **DTO Pattern**: API models separate from domain models
3. **Validation**: Bean Validation for input validation
4. **Exception Handling**: Centralized error management
5. **Transaction Management**: Proper transaction boundaries
6. **Caching**: Performance optimization for read-heavy operations
7. **CORS Configuration**: Proper API access configuration
8. **Logging**: Structured logging configuration
9. **Database Design**: Proper entity relationships and constraints
10. **Code Organization**: Package-by-feature structure