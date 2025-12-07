# SOA Product Statistics - Backend

This is the Spring Boot backend for **Activity 7 - Manage product-related statistics**.

## What's included
- Spring Boot 3 (Java 17)
- Spring Data JPA
- MySQL driver
- Entities: Category, Product, Client, Currency, Invoice, InvoiceLine
- DTOs: ProductStatDTO, OutOfStockProductDTO
- Repository: ProductRepository (queries for best-selling products)
- Metier (business) layer and REST controllers

## Project structure
```
src/main/java/com/soa/project
  ├─ ProjectApplication.java
  ├─ entities/
  ├─ dto/
  ├─ repository/
  ├─ metier/
  │   ├─ interfaces/
  │   └─ impl/
  └─ services/
      ├─ interfaces/
      └─ impl/
src/main/resources/application.properties
pom.xml
```

## Setup (local)
1. Install Java 17 and Maven.
2. Install MySQL and create a root user (or use existing).
3. Update `src/main/resources/application.properties`:
   - `spring.datasource.username`
   - `spring.datasource.password`
   - (Optional) `spring.datasource.url`

4. Build and run:
```bash
mvn clean install
mvn spring-boot:run
```

The app starts on `http://localhost:8080`.

## Endpoints
- `GET /api/statistics/products/best-selling?limit=10`
- `GET /api/statistics/products/best-selling/year/{year}?limit=10`
- `GET /api/statistics/products/out-of-stock`
- `GET /api/statistics/products/years`

## Sample SQL (quick seed)
```sql
CREATE DATABASE IF NOT EXISTS soa_project;
USE soa_project;

INSERT INTO category (id, code, label) VALUES (1, 'LAP', 'Laptops');

INSERT INTO product (id, code, name, unit_price, stock_quantity, purchase_date, category_id)
 VALUES (1, 'LP100', 'ThinkPad X1', 1200.00, 0, '2024-01-10', 1);

INSERT INTO client (id, code, last_name, first_name, address, phone, email, active)
 VALUES (1, 'C001', 'Doe', 'John', 'Somewhere', '12345678', 'john@example.com', 1);

INSERT INTO invoice (id, invoice_number, invoice_date, client_id, currency_id)
 VALUES (1, 'INV001', '2024-06-15', 1, NULL);

INSERT INTO invoice_line (id, invoice_id, product_id, quantity, unit_price)
 VALUES (1, 1, 1, 5, 1200.00);
```

## Branching workflow (recommended)
- `main` (protected)
- `backend-dev` (work here, open PR to main)
- Use PRs for code review.

## Notes
- Replace `YOUR_MYSQL_PASSWORD` in `application.properties`.
- If you need a Docker compose setup or frontend starter, ask and I'll generate it.
