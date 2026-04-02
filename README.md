# Client & Order Management API

REST API desenvolvida com **Spring Boot** para gerenciamento de relacionamento **One-to-Many (1:N)** entre **Clientes** e **Pedidos**.

O foco principal deste projeto é a **validação da camada de serviço**, **integridade relacional**, uso de **Spring Data JPA** e **queries customizadas**.

---

## 📌 Sobre o Projeto

Este sistema permite:

- Cadastro de clientes
- Cadastro de pedidos vinculados a um cliente
- Validação para impedir pedidos com clientes inexistentes
- Consulta de pedidos e clientes
- Filtros personalizados com JPA
- Ordenação de pedidos por ID

O projeto foi desenvolvido como parte da **Atividade 2 - Spring Boot Relationship Validation**.

---

## 🛠️ Tecnologias Utilizadas

- Java 17+
- Spring Boot
- Spring Web
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- Lombok

---

## 📂 Estrutura do Projeto

```bash
src
 ├── controller
 ├── service
 ├── repository
 ├── dto
 ├── entity
 ├── exception
 └── config
```

---

## 📌 Relacionamento entre Entidades

O sistema utiliza relacionamento **One-to-Many (1:N)**:

```text
Client (1) ---- (N) Order
```

Um cliente pode possuir vários pedidos.

---

## 📦 Entidades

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

Queries customizadas implementadas no `OrderRepository`:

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

A camada de serviço garante a integridade relacional.

Antes de salvar um pedido, o sistema valida se o cliente existe.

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

## 🔌 Endpoints da API

### 👤 Clientes

| Método | Endpoint | Descrição |
|---------|----------|------------|
| POST | `/clients` | Cadastrar cliente |
| GET | `/clients` | Listar clientes |

---

### 📦 Pedidos

| Método | Endpoint | Descrição |
|---------|----------|------------|
| POST | `/orders` | Criar pedido |
| GET | `/orders` | Listar todos |
| GET | `/orders/{id}` | Buscar por ID |
| GET | `/orders/search?id=1&description=test` | Filtro por ID + descrição |
| GET | `/orders/client/{id}` | Buscar pedidos por cliente |
| GET | `/orders/client/{id}/sorted` | Pedidos ordenados por ID |

---

## 📥 Exemplo de Requisição

### Criar Cliente

```json
{
  "name": "Daniel"
}
```

---

### Criar Pedido

```json
{
  "description": "Notebook Dell",
  "clientId": 1
}
```

---

## 📤 Exemplo de Resposta

```json
{
  "id": 1,
  "description": "Notebook Dell",
  "client": {
    "id": 1,
    "name": "Daniel"
  }
}
```

---

## ✅ Requisitos Implementados

- [x] Register Client
- [x] Register Order linked to Client ID
- [x] Prevent order creation for invalid Client ID
- [x] List orders with client details
- [x] Search by client ID
- [x] Filter by client name and description
- [x] List client orders sorted by ID

---

## 🚀 Como Executar o Projeto

### 1. Clonar repositório

```bash
git clone https://github.com/seu-usuario/seu-repositorio.git
```

---

### 2. Entrar no projeto

```bash
cd client-order-api
```

---

### 3. Rodar aplicação

```bash
mvn spring-boot:run
```

---

## 🌐 Base URL

```text
http://localhost:8080
```

---

## 🎯 Objetivo do Projeto

Este projeto foi criado para praticar:

- Relacionamentos JPA
- Spring Boot REST API
- DTOs
- Exception Handling
- Service Validation
- Query Methods
- Boas práticas em arquitetura em camadas

---

## 👨‍💻 Autor

Desenvolvido por **Daniel**  
Full Stack Developer | Java | Spring Boot | SQL
