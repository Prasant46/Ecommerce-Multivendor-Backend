# E-commerce MultiVendor Platform

A comprehensive multi-vendor e-commerce solution built with Spring Boot, featuring product management, order processing, and vendor administration.

## 🚀 Features

- **Vendor Management**: Complete vendor onboarding and profile management
- **Product Catalog**: CRUD operations for products with categories
- **Shopping Cart**: User cart functionality with session management
- **Order Processing**: Complete order lifecycle management
- **Authentication**: JWT-based secure authentication
- **Email Notifications**: Order confirmations and status updates

## 🛠 Tech Stack

- **Backend**: Spring Boot 3.x
- **Database**: PostgreSQL
- **ORM**: Hibernate/JPA
- **Authentication**: JWT
- **Build Tool**: Maven
- **Java Version**: 17+

## 📦 Prerequisites

- Java 17+
- Maven 3.6.3+
- PostgreSQL 12+
- Git

## 🚀 Getting Started

1. **Clone the repository**
   ```bash
   git clone [https://github.com/yourusername/ecommerce-multivendor.git](https://github.com/yourusername/ecommerce-multivendor.git)
   cd ecommerce-multivendor


## 🔧 Configuration

Update `application.properties` with your configuration:

```properties
# Database
spring.datasource.url=jdbc:postgresql://localhost:5432/your_db
spring.datasource.username=your_username
spring.datasource.password=your_password

# JWT
jwt.secret=your_jwt_secret
jwt.expiration=86400000

# Email
spring.mail.host=smtp.example.com
spring.mail.port=587
spring.mail.username=your_email@example.com
spring.mail.password=your_email_password
