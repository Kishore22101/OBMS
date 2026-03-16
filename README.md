# Online Bookstore Management System (OBMS)

![Java](https://img.shields.io/badge/Java-17-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.3-brightgreen)
![Thymeleaf](https://img.shields.io/badge/Thymeleaf-3.1-005F0F)
![MySQL](https://img.shields.io/badge/MySQL-8.x-4479A1)
![Build](https://img.shields.io/badge/Build-Maven-C71A36)

An online bookstore management system built with Spring Boot, MySQL, and Thymeleaf to manage books, customers, carts, orders, and payments through a Rayel-themed user interface.

## Repository Description

Use this line as the GitHub repository description:

"Spring Boot Online Bookstore Management System with authentication, cart, orders, payments, MySQL, and Rayel-themed Thymeleaf UI."

## Features

- User registration and login (Spring Security)
- Browse/search books by title or author
- Add to cart, update quantities, and remove items
- Checkout flow with payment integration abstraction
- Order history and order detail pages

## Tech Stack

- Java 17
- Spring Boot 3
- Spring Data JPA
- Spring Security
- Thymeleaf
- MySQL

## Project Structure

- `src/main/java/com/obms/model` - JPA entities and enums
- `src/main/java/com/obms/repository` - Data repositories
- `src/main/java/com/obms/service` - Business logic and payment integration
- `src/main/java/com/obms/controller` - MVC controllers
- `src/main/resources/templates` - Thymeleaf views
- `src/main/resources/static/css/rayel.css` - Rayel style theme

## Database Configuration

Default config in `src/main/resources/application.properties`:

- URL: `jdbc:mysql://localhost:3306/obms?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=UTC`
- Username: `root`
- Password: `root`

Update these values as needed for your local MySQL setup.

## Seed Data

On first run, the app seeds:

- Admin user: `admin` / `Admin@123`
- Sample books

## Run

1. Ensure Java 17 is installed.
2. Start MySQL server.
3. From the project root, run:

```bash
./mvnw spring-boot:run
```

On Windows PowerShell:

```powershell
.\mvnw.cmd spring-boot:run
```

4. Open `http://localhost:8080`

## Dev Profile (No MySQL)

For local testing without MySQL, use the in-memory H2 dev profile:

```bash
./mvnw spring-boot:run -Dspring-boot.run.profiles=dev
```

On Windows PowerShell:

```powershell
.\mvnw.cmd spring-boot:run "-Dspring-boot.run.profiles=dev"
```

## Screenshots

Add screenshots under `docs/screenshots/` and update the links below.

| Page | Preview |
|------|---------|
| Login | ![Login](docs/screenshots/login.png) |
| Catalog | ![Catalog](docs/screenshots/catalog.png) |
| Cart | ![Cart](docs/screenshots/cart.png) |
| Orders | ![Orders](docs/screenshots/orders.png) |

## Payment Integration Notes

Current implementation uses `MockPaymentGateway` for demo integration.
You can replace it with a real gateway implementation by changing `PaymentGateway`.
