# Movie Ticket System - Event-Driven Architecture

Full sample project for **Buổi 6 — Event-Driven Architecture** using:

- Spring Boot 3
- Spring Cloud Gateway
- RabbitMQ
- MySQL
- React + Vite

## Services

- `api-gateway` -> port `8080`
- `user-service` -> port `8081`
- `movie-service` -> port `8082`
- `booking-service` -> port `8083`
- `payment-service` -> port `8084`
- `notification-service` -> port `8085`
- `frontend-react` -> port `5173`

## Main event flow

1. User register -> `USER_REGISTERED`
2. Create booking -> `BOOKING_CREATED`
3. Payment listens `BOOKING_CREATED`
4. Payment randomly publishes:
   - `PAYMENT_COMPLETED`
   - or `BOOKING_FAILED`
5. Booking listens payment result to update booking status
6. Notification listens payment result to log notification

## Requirements

- Java 17+
- Maven 3.9+
- Node.js 18+
- Docker Desktop or local RabbitMQ/MySQL

## Quick start

### Option A - run RabbitMQ + MySQL with Docker first

```bash
docker compose up -d
```

This starts:
- RabbitMQ: `localhost:5672`
- RabbitMQ UI: `http://localhost:15672` (`guest/guest`)
- MySQL: `localhost:3306` (`root/123456`)

### Run backend services

Open one terminal per service:

```bash
cd user-service && mvn spring-boot:run
cd movie-service && mvn spring-boot:run
cd booking-service && mvn spring-boot:run
cd payment-service && mvn spring-boot:run
cd notification-service && mvn spring-boot:run
cd api-gateway && mvn spring-boot:run
```

### Run frontend

```bash
cd frontend-react
npm install
npm run dev
```

Frontend: `http://localhost:5173`

## Test flow

### 1) Add movies
`POST http://localhost:8080/api/movies`

```json
{
  "title": "Avengers: Endgame",
  "genre": "Action",
  "duration": 180,
  "showtime": "2026-04-22 19:00",
  "price": 80000
}
```

### 2) Register user
`POST http://localhost:8080/api/users/register`

```json
{
  "username": "dat",
  "email": "dat@gmail.com",
  "password": "123456"
}
```

### 3) Login
`POST http://localhost:8080/api/users/login`

```json
{
  "email": "dat@gmail.com",
  "password": "123456"
}
```

### 4) Create booking
`POST http://localhost:8080/api/bookings`

```json
{
  "userId": 1,
  "movieId": 1,
  "movieName": "Avengers: Endgame",
  "seats": ["A1", "A2"],
  "totalAmount": 160000
}
```

### 5) View all bookings
`GET http://localhost:8080/api/bookings`

## Important notes

- Services do **not** call each other directly.
- Communication is done through RabbitMQ events.
- Booking status changes asynchronously:
  - `PENDING_PAYMENT`
  - `CONFIRMED`
  - `FAILED`

## Demo logs you should see

```text
[UserService] Published USER_REGISTERED for userId=1
[BookingService] Published BOOKING_CREATED for bookingId=1
[PaymentService] Consumed BOOKING_CREATED for bookingId=1
[PaymentService] Published PAYMENT_COMPLETED for bookingId=1
[BookingService] Updated booking #1 -> CONFIRMED
[NotificationService] User 1 đã đặt đơn #1 thành công
```
