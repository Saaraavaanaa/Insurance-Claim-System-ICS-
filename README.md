# Insurance Claim System (ICS)

A Spring Boot REST API for managing insurance policies and processing health insurance claims end-to-end — from submission through policy validation, document verification, fraud detection, and payment.

## Features

- **JWT authentication** with role-based access (`ADMIN`, `CX`)
- **Policy management** — create and list health insurance policies with coverage, members, and premium payments
- **Claim lifecycle** — automated async workflow with audit trail
- **Document uploads** — store claim documents (hospital bill, discharge summary, prescription) in MongoDB
- **Fraud detection** — duplicate-claim checks before approval
- **Notifications** — Kafka-based event publishing with email alerts via SMTP
- **Retry scheduler** — resumes claims waiting on document verification every 30 seconds
- **OpenAPI docs** — interactive API documentation via SpringDoc

## Tech Stack

| Layer | Technology |
|-------|------------|
| Framework | Spring Boot 3.2.5, Java 17 |
| Relational DB | MySQL (claims, policies, users, workflow) |
| Document Store | MongoDB (claim documents) |
| Messaging | Apache Kafka |
| Security | Spring Security + JWT |
| Email | Spring Mail (SMTP) |
| Build | Maven |

## Claim Workflow

When a customer submits a claim, the system processes it asynchronously through these stages:

```mermaid
flowchart LR
    A[CREATED] --> B[Policy Validation]
    B --> C[Document Verification]
    C --> D[Fraud Check]
    D --> E[Payment Processing]
    E --> F[COMPLETED]
    B --> R[REJECTED]
    C --> R
    D --> R
    E --> R
```

On completion or rejection, a notification is published to Kafka and an email is sent to the configured recipient.

## Prerequisites

- Java 17+
- Maven 3.6+
- MySQL 8 (running on `localhost:3306`)
- MongoDB (running on `localhost:27017`)
- Apache Kafka (running on `localhost:9092`)
- SMTP credentials (optional — required for email notifications)

## Getting Started

### 1. Clone and configure

Copy the example local config and add your secrets (this file is **gitignored** and will not be pushed to GitHub):

```bash
cp src/main/resources/application-local.properties.example \
   src/main/resources/application-local.properties
```

Edit `application-local.properties` with your MySQL password, JWT secret, and optional SMTP credentials:

```properties
spring.datasource.password=your_mysql_password
jwt.secret=your-local-jwt-secret-key-min-32-chars
spring.mail.username=your-email@gmail.com
spring.mail.password=your-gmail-app-password
ics.notification.email=your-email@example.com
```

Non-secret defaults live in `application.properties`. The app also accepts environment variables such as `DB_PASSWORD`, `JWT_SECRET`, and `SPRING_MAIL_PASSWORD`.

The application runs on **port 8082** by default.

### 2. Build and run

```bash
mvn clean install
mvn spring-boot:run
```

Or run the main class directly:

```bash
java -jar target/ICS.jar
```

### 3. Seed data

On startup, the application automatically:

- Creates `ADMIN` and `CX` roles
- Seeds 10 customer users (`cxuser1@example.com` … `cxuser10@example.com`, password: `123456`)
- Loads sample policies from `src/main/resources/policies.json`

Create an admin account via the public signup endpoint:

```bash
curl -X POST http://localhost:8082/ics/v1/signup/admin \
  -H "Content-Type: application/json" \
  -d '{
    "first_name": "Admin",
    "last_name": "User",
    "email": "admin@example.com",
    "password": "admin123"
  }'
```

## Authentication

Most endpoints require a JWT bearer token. Login to obtain one:

```bash
curl -X POST http://localhost:8082/ics/v1/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "cxuser1@example.com",
    "password": "123456"
  }'
```

Use the returned `access_token` in subsequent requests:

```
Authorization: Bearer <access_token>
```

## API Endpoints

Base path: `/ics/v1`

| Method | Endpoint | Role | Description |
|--------|----------|------|-------------|
| `POST` | `/login` | Public | Authenticate and receive JWT |
| `POST` | `/signup/admin` | Public | Register an admin user |
| `POST` | `/signup/cx` | Authenticated | Register a customer user |
| `GET` | `/users/{id}` | ADMIN | Get user by ID |
| `GET` | `/users/search?status=` | ADMIN | Search users by account status |
| `POST` | `/policies` | ADMIN, CX | Create a policy |
| `GET` | `/policies` | ADMIN, CX | List all policies |
| `POST` | `/claims` | CX | Submit a new claim |
| `GET` | `/claims/{claimId}` | ADMIN, CX | Get claim details |
| `POST` | `/documents/claims/{claimId}` | Authenticated | Upload claim documents (multipart) |

### Example: Submit a claim

```bash
curl -X POST http://localhost:8082/ics/v1/claims \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer <token>" \
  -d '{
    "policyNumber": "POL000001",
    "hospitalName": "City Hospital",
    "claimType": "HOSPITALIZATION",
    "requestedAmount": 50000,
    "admissionDate": "2026-03-01",
    "dischargeDate": "2026-03-05"
  }'
```

### Example: Upload documents

Upload three files as multipart form data:

```bash
curl -X POST http://localhost:8082/ics/v1/documents/claims/1 \
  -H "Authorization: Bearer <token>" \
  -F "hospitalBill=@bill.pdf" \
  -F "dischargeSummary=@summary.pdf" \
  -F "prescription=@prescription.pdf"
```

## API Documentation

SpringDoc OpenAPI UI is available at:

```
http://localhost:8082/swagger-ui.html
```

## Project Structure

```
src/main/java/org/ics/
├── auth/           # Authentication, users, roles, JWT sessions
├── claim/          # Claim entities, repository, service, controller
├── policy/         # Policy management
├── document/       # Document upload and verification (MongoDB)
├── fraud/          # Fraud detection logic
├── payment/        # Payment processing
├── workflow/       # Workflow state and audit trail
├── notification/   # Kafka producer/consumer and email service
├── async/          # Async claim workflow processor
├── scheduler/      # Retry scheduler for pending claims
├── security/       # JWT authentication filter
└── config/         # Security and async configuration
```

## Response Format

All endpoints return a consistent wrapper:

```json
{
  "status": "SUCCESS",
  "message": "Claim Created Successfully",
  "data": { }
}
```

## License

This project is provided as-is for learning and development purposes.
