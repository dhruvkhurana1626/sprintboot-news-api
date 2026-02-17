📰 Spring Boot News API
📌 Overview

This is a simple Spring Boot backend application that consumes an external News API and exposes a REST endpoint to fetch country-specific news.

The project was built to understand:
External API integration in Spring Boot
HTTP request/response handling
DTO mapping
Clean layered architecture
Swagger API documentation

🛠 Tech Stack
Java 17+
Spring Boot
Maven
RestTemplate

Springdoc OpenAPI (Swagger)

🏗 Project Structure
com.example.NewsApp
│
├── configuration
│   └── AppConfig
│
├── controller
│   └── NewsController
│
├── service
│   └── NewsService
│
├── dto
│   └── NewsResponse
│
├── models
│   └── Article
│
└── NewsAppApplication


Architecture pattern:
Controller → Service → External API

🚀 Features
Fetch news by country code
External API integration using RestTemplate
JSON response handling
Swagger UI documentation
Clean REST endpoint design
