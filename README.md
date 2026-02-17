# 📰 NewsApp – External API Integration with Spring Boot

NewsApp is a Spring Boot backend application that:

- Fetches news using an external News API
- Integrates with a separate E-commerce service
- Demonstrates service-to-service communication using RestTemplate
- Implements global exception handling with custom error response format

---

## 🚀 Features

### 1️⃣ News API Integration
- Fetch top headlines by country
- Uses `RestTemplate.getForEntity()`
- Maps JSON response to `NewsResponse`

### 2️⃣ E-commerce Service Integration
- Calls external E-commerce API using `RestTemplate.exchange()`
- Sends `CustomerRequest` as POST body
- Receives `CustomerResponse`
- Handles service unavailability properly

### 3️⃣ Global Exception Handling
- `@RestControllerAdvice`
- Custom exceptions:
  - `ResourceNotFoundException`
  - `ExternalServiceUnavailableException`
- Standardized error response format:

```json
{
  "message": "Error message",
  "status": 503,
  "timestamp": "2026-02-18T02:00:00"
}
