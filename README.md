# 🚗 Taxi Booking Microservice System

A comprehensive microservice-based taxi booking system similar to Ola/Uber, built with Spring Boot and Spring Cloud.

## 📋 Table of Contents
- [Overview](#overview)
- [Architecture](#architecture)
- [Services](#services)
- [Prerequisites](#prerequisites)
- [Installation & Setup](#installation--setup)
- [Running the Application](#running-the-application)
- [API Endpoints](#api-endpoints)
- [Database Configuration](#database-configuration)
- [Monitoring](#monitoring)
- [Technologies Used](#technologies-used)

## 🎯 Overview

This project implements a distributed taxi booking system with multiple microservices working together to provide a complete ride-hailing solution. The system includes driver management, cab management, service discovery, API gateway, and monitoring capabilities.

## 🏗️ Architecture

```
┌─────────────────┐    ┌─────────────────┐    ┌─────────────────┐
│   API Gateway   │    │  Service Registry│    │  Admin Server   │
│   (Port: 8765)  │    │   (Port: 8761)   │    │   (Port: 1111)  │
└─────────────────┘    └─────────────────┘    └─────────────────┘
         │                       │                       │
         └───────────────────────┼───────────────────────┘
                                 │
         ┌───────────────────────┼───────────────────────┐
         │                       │                       │
┌─────────────────┐    ┌─────────────────┐    ┌─────────────────┐
│  Driver Service │    │   Cab Service   │    │  Commons DTOs   │
│   (Port: 8081)  │    │   (Port: 8081)  │    │   (Shared)     │
└─────────────────┘    └─────────────────┘    └─────────────────┘
         │                       │
         └───────────────────────┘
                    │
            ┌─────────────────┐
            │  Apache Kafka   │
            │  (Port: 9092)   │
            └─────────────────┘
```

## 🔧 Services

### 1. **Service Registry** (Eureka Server)
- **Port**: 8761
- **Purpose**: Service discovery and registration
- **Technology**: Spring Cloud Netflix Eureka

### 2. **API Gateway**
- **Port**: 8765
- **Purpose**: Single entry point for all client requests
- **Technology**: Spring Cloud Gateway
- **Features**: Service discovery integration, load balancing

### 3. **Driver Service**
- **Port**: 8081
- **Purpose**: Manages driver information and operations
- **Database**: MySQL (driver database)
- **Features**: Driver registration, status updates, location tracking

### 4. **Cab Service**
- **Port**: 8081
- **Purpose**: Manages cab/vehicle information and operations
- **Database**: MySQL (cab database)
- **Features**: Cab registration, type management, status tracking

### 5. **Admin Server**
- **Port**: 1111
- **Purpose**: Monitoring and administration dashboard
- **Technology**: Spring Boot Admin
- **Features**: Health monitoring, metrics, service management

### 6. **Commons DTOs**
- **Purpose**: Shared data transfer objects
- **Features**: Common DTOs for Cab, Driver, Events, and Enums

## 📋 Prerequisites

- **Java**: 21
- **Maven**: 3.6+
- **MySQL**: 8.0+
- **Apache Kafka**: 2.8+
- **IDE**: IntelliJ IDEA or Eclipse

## 🚀 Installation & Setup

### 1. Clone the Repository
```bash
git clone <repository-url>
cd Practice-Microservice
```

### 2. Database Setup
Create two MySQL databases:
```sql
CREATE DATABASE driver;
CREATE DATABASE cab;
```

### 3. Start Required Services
```bash
# Start MySQL (ensure it's running on port 3306)
# Start Apache Kafka (ensure it's running on port 9092)
```

### 4. Build the Project
```bash
# Build all modules
mvn clean install

# Or build specific modules
cd taxi-booking
mvn clean install
```

## 🏃‍♂️ Running the Application

**Start services in the following order:**

### 1. Service Registry (Eureka Server)
```bash
cd Service_Registry-main
mvn spring-boot:run
```
- **URL**: http://localhost:8761
- **Status**: Service registry dashboard

### 2. Admin Server
```bash
cd Admin-Server/Admin-Server
mvn spring-boot:run
```
- **URL**: http://localhost:1111
- **Status**: Admin dashboard for monitoring

### 3. Driver Service
```bash
cd taxi-booking/driver-service
mvn spring-boot:run
```
- **URL**: http://localhost:8081
- **Database**: driver

### 4. Cab Service
```bash
cd taxi-booking/cab-service
mvn spring-boot:run
```
- **URL**: http://localhost:8081
- **Database**: cab

### 5. API Gateway
```bash
cd API_Gateway
mvn spring-boot:run
```
- **URL**: http://localhost:8765
- **Status**: Gateway for all services

## 🔌 API Endpoints

### Driver Service (Port 8081)
```
GET    /api/drivers          - Get all drivers
POST   /api/drivers          - Create new driver
GET    /api/drivers/{id}     - Get driver by ID
PUT    /api/drivers/{id}     - Update driver
DELETE /api/drivers/{id}     - Delete driver
```

### Cab Service (Port 8081)
```
GET    /api/cabs             - Get all cabs
POST   /api/cabs             - Create new cab
GET    /api/cabs/{id}        - Get cab by ID
PUT    /api/cabs/{id}        - Update cab
DELETE /api/cabs/{id}        - Delete cab
```

### API Gateway (Port 8765)
```
All service endpoints are accessible through the gateway:
http://localhost:8765/driver-service/api/drivers
http://localhost:8765/cab-service/api/cabs
```

## 🗄️ Database Configuration

### Driver Service Database
- **Database**: driver
- **Username**: root
- **Password**: 8999
- **Tables**: driver, driver_status

### Cab Service Database
- **Database**: cab
- **Username**: root
- **Password**: 8999
- **Tables**: cab

## 📊 Monitoring

### Service Registry Dashboard
- **URL**: http://localhost:8761
- **Features**: View registered services, health status

### Admin Server Dashboard
- **URL**: http://localhost:1111
- **Features**: 
  - Service health monitoring
  - Metrics and performance data
  - Log management
  - JVM monitoring

## 🛠️ Technologies Used

### Backend
- **Spring Boot**: 3.5.6
- **Spring Cloud**: 2025.0.0
- **Spring Data JPA**: Data persistence
- **Spring Kafka**: Event-driven communication
- **MySQL**: Database
- **Apache Kafka**: Message broker

### Microservices Architecture
- **Spring Cloud Gateway**: API Gateway
- **Netflix Eureka**: Service Discovery
- **Spring Boot Admin**: Monitoring

### Development Tools
- **Maven**: Build tool
- **Lombok**: Code generation
- **Spring Boot Actuator**: Health checks
- **OpenAPI/Swagger**: API documentation

## 🔄 Event-Driven Communication

The system uses Apache Kafka for asynchronous communication between services:
- **Cab Events**: Cab status updates, registration
- **Driver Events**: Driver status changes, location updates
- **Status Updates**: Real-time status synchronization

## 📝 Key Features

- ✅ **Service Discovery**: Automatic service registration and discovery
- ✅ **API Gateway**: Single entry point with load balancing
- ✅ **Event-Driven**: Asynchronous communication via Kafka
- ✅ **Monitoring**: Comprehensive health monitoring and metrics
- ✅ **Database Per Service**: Isolated data storage
- ✅ **RESTful APIs**: Standard REST endpoints
- ✅ **Microservice Architecture**: Scalable and maintainable

## 🚨 Important Notes

1. **Port Conflicts**: Ensure no port conflicts when running multiple services
2. **Database Setup**: Create databases before starting services
3. **Kafka Setup**: Ensure Kafka is running before starting services
4. **Service Order**: Start services in the specified order for proper initialization
5. **Configuration**: Update database credentials in application.properties if needed

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Test thoroughly
5. Submit a pull request

## 📄 License

This project is for educational purposes and practice with microservices architecture.

---

**Happy Coding! 🚀**
