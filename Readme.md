#  Credit Analysis API

A RESTful API built with Spring Boot for performing credit analysis based on customer data, including integration with external services (CEP lookup) and persistence of audit logs in PostgreSQL.

---

##  Overview

The **Credit Analysis API** is responsible for:

- Receiving credit analysis requests
- Validating customer data
- Performing external CEP (postal code) lookup via ViaCEP API
- Persisting audit logs of all CEP consultations
- Structuring data for future credit decision engines

---

##  Architecture

The project follows a layered architecture:


### Key Principles:
- Separation of concerns
- DTO-based communication
- Clean architecture approach
- External API integration via WebClient
- Audit logging for traceability

---

## 🛠️ Tech Stack

- Java 17
- Spring Boot 4.1.0
- Spring Web MVC
- Spring WebFlux (WebClient)
- Spring Data JPA
- PostgreSQL
- Hibernate Validator
- Lombok
- ModelMapper
- SpringDoc OpenAPI (Swagger)
- Jackson Databind
- JUnit 5

---

##  Main Features

### Credit Analysis
- Receives customer credit request
- Processes data for future scoring engine
- Structured DTO validation

### CEP Lookup Integration
- External integration with ViaCEP API
- Returns address information by postal code
- Handles errors and invalid CEPs

### Audit Logs
- Stores all CEP consultations
- Persists:
    - Request timestamp
    - CEP searched
    - API response (JSON)
    - Status (SUCCESS / ERROR)
    - Message

---

## 🌐 External Integration

### ViaCEP API
