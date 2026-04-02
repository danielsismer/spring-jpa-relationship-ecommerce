# Client & Order Management API

REST API developed with **Spring Boot** to manage **One-to-Many (1:N)** relationships between **Clients** and **Orders**.

The main focus of this project is **service-layer validation**, **relational integrity**, use of **Spring Data JPA**, and **custom query methods**.

---

## 📌 About the Project

This system allows:

- Client registration
- Order creation linked to a client
- Validation to prevent orders for non-existent clients
- Client and order listing
- Custom filtering with JPA queries
- Order sorting by ID

This project was developed as part of **Activity 2 - Spring Boot Relationship Validation**.

---

## 🛠️ Technologies Used

- Java 17+
- Spring Boot
- Spring Web
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- Lombok

---

## 📂 Project Structure

```bash
src
 ├── presentation
 ├── application
 ├── infrastructure
 └── domain
```

---

## 📌 Entity Relationship

The system uses a **One-to-Many (1:N)** relationship:

```text
Client (1) ---- (N) Order
```

One client can have multiple orders.

---

## 📦 Entities

### Client

```java
@Entity
public class Client {
    private Long id;
    private String name;
}
```

### Order

```java
@Entity
public class Order {
    private Long id;
    private String description;
    
    @ManyToOne
    private Client client;
}
```

---

## 🛠️ Repository Layer

Custom query methods implemented in `OrderRepository`:

```java
public interface OrderRepository extends JpaRepository<Order, Long> {

    Optional<Order> findByIdAndDescription(Long id, String description);

    List<Order> findByClientId(Long clientId);

    List<Order> findByClientNameContainingIgnoreCase(String name);

    List<Order> findByClientIdOrderByIdAsc(Long clientId);
}
```

---

## ⚙️ Service Layer Validation

The service layer ensures relational integrity.

Before saving an order, the system validates whether the client exists.

```java
public Order save(OrderRequestDTO dto) {
    Client client = clientRepository.findById(dto.getClientId())
        .orElseThrow(() -> new ResourceNotFoundException("Client ID not found"));

    Order order = new Order();
    order.setDescription(dto.getDescription());
    order.setClient(client);

    return orderRepository.save(order);
}
```

---

## 🔌 API Endpoints

### 👤 Clients

| Method | Endpoint | Description |
|---------|----------|-------------|
| POST | `/clients` | Register a new client |
| GET | `/clients` | List all clients |

---

### 📦 Orders

| Method | Endpoint | Description |
|---------|----------|-------------|
| POST | `/orders` | Create a new order |
| GET | `/orders` | List all orders |
| GET | `/orders/{id}` | Find order by ID |
| GET | `/orders/search?id=1&description=test` | Filter by ID and description |
| GET | `/orders/client/{id}` | List orders by client ID |
| GET | `/orders/client/{id}/sorted` | List client orders sorted by ID |

---

## 📥 Request Example

### Create Client

```json
{
  "name": "Daniel"
}
```

---

### Create Order

```json
{
  "description": "Dell Notebook",
  "clientId": 1
}
```

---

## 📤 Response Example

```json
{
  "id": 1,
  "description": "Dell Notebook",
  "client": {
    "id": 1,
    "name": "Daniel"
  }
}
```

---

## ✅ Implemented Requirements

- [x] Register Client
- [x] Register Order linked to Client ID
- [x] Prevent order creation for invalid Client ID
- [x] List orders with client details
- [x] Search by client ID
- [x] Filter by client name and description
- [x] List client orders sorted by ID

---

## 🚀 How to Run the Project

### 1. Clone the repository

```bash
git clone https://github.com/your-username/your-repository.git
```

---

### 2. Navigate to the project folder

```bash
cd client-order-api
```

---

### 3. Run the application

```bash
mvn spring-boot:run
```

---

## 🌐 Base URL

```text
http://localhost:8080
```

---

## 🎯 Project Goals

This project was created to practice:

- JPA relationships
- Spring Boot REST API development
- DTO usage
- Exception handling
- Service-layer validation
- Custom query methods
- Layered architecture best practices

---

## 👨‍💻 Author

Developed by **Daniel**  
Full Stack Developer | Java | Spring Boot | SQL
