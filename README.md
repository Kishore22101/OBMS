# Online Bookstore Management System (OBMS)

An online bookstore management system built with Spring Boot, MySQL, and Thymeleaf to manage books, customers, carts, orders, and payments through a Rayel-themed user interface.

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

1. Ensure Java 17 and Maven are installed.
2. Start MySQL server.
3. From the project root, run:

```bash
mvn spring-boot:run
```

4. Open `http://localhost:8080`

## Payment Integration Notes

Current implementation uses `MockPaymentGateway` for demo integration.
You can replace it with a real gateway implementation by changing `PaymentGateway`.
