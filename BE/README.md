# 🏁 CodeCraft 2026 (Backend): Car Garage Management System — Oman Edition

## Background

**CodeCraft Garage** is a growing automotive workshop in Oman that provides services such as oil changes, tire replacement, AC repair, diagnostics, and general vehicle maintenance.

The garage currently relies heavily on manual records and paper-based processes. As the number of customers and vehicles increases, this creates several problems:

- Customer and vehicle information is difficult to track
- Previous service history can be lost
- Staff have limited visibility into vehicles currently inside the workshop
- Mechanics may not have a clear view of their assigned jobs
- Service job statuses are updated manually
- Invoice calculations can contain human errors
- Oman VAT must be calculated correctly for every invoice
- Management has no centralized view of workshop activity and revenue

Your mission is to build the **backend API** that powers a modern Car Garage Management System.

The system should provide a reliable REST API for managing customers, vehicles, mechanics, service jobs, invoices, and garage statistics.

---

## Problem Statement

Build a **backend-only REST API** for a car garage management system operating in Oman.

The system must allow garage staff to:

- Manage customers
- Register and manage vehicles
- Manage mechanics
- Create and manage service jobs
- Assign mechanics to service jobs
- Track vehicle/service status
- Generate invoices
- Automatically calculate 5% Oman VAT
- Calculate invoice totals in OMR
- View garage statistics
- Track the current vehicles and jobs inside the workshop

> This is a **backend-only challenge**. No frontend is required.

The backend must expose APIs that could be consumed by a React, mobile, desktop, or any other frontend application.

---

# Challenge Duration

**4 Hours**

Suggested development schedule:

| Time        | Focus                                         |
| ----------- | --------------------------------------------- |
| 0:00 – 0:30 | Requirements, database design & project setup |
| 0:30 – 1:30 | Entities, relationships & database            |
| 1:30 – 2:30 | CRUD APIs & business logic                    |
| 2:30 – 3:15 | Service jobs, status flow & invoicing         |
| 3:15 – 3:40 | Validation & exception handling               |
| 3:40 – 4:00 | Testing, README & GitHub submission           |

> Focus on a working MVP first. Bonus features should only be attempted after the core requirements are complete.

---

# Entities

You must model at least the following entities:

- **Customer**
- **Vehicle**
- **Mechanic**
- **ServiceJob**
- **Invoice**

You may add supporting entities where appropriate, such as:

- `ServiceType`
- `JobStatus`
- `InvoiceItem`
- `Part`
- `Notification`
- `User`
- `Role`
- `AuditLog`

---

# Entity Relationships

A basic relationship structure could be:

```text
Customer
   │
   │ 1 : Many
   ▼
Vehicle
   │
   │ 1 : Many
   ▼
ServiceJob
   │
   ├──────────────► Mechanic
   │
   │ 1 : 1
   ▼
Invoice
```

You are responsible for designing the database relationships correctly.

---

# Customer

A customer represents the owner of one or more vehicles.

Customer information should include at minimum:

- ID
- Name
- Phone number
- Created date

A customer may own multiple vehicles.

### Required capabilities

- Create customer
- Get all customers
- Get customer by ID
- Update customer
- Delete customer
- View customer's vehicles

---

# Vehicle

A vehicle must belong to a customer.

Vehicle information should include:

- ID
- Customer
- Plate number
- Make
- Model
- Year
- Created date

### Required capabilities

- Register vehicle
- Get all vehicles
- Get vehicle by ID
- Update vehicle
- Delete vehicle
- Get vehicle service history

---

# Oman Plate Number

The backend must validate the vehicle plate number.

Examples:

```text
1234 A
4567 B
8901 M
```

The implementation may support Arabic and/or Latin letters.

Invalid examples:

```text
ABC 123
12345
1234
A 1234
```

The exact validation pattern should be documented in the README.

---

# Mechanic

A mechanic represents a garage employee responsible for performing service jobs.

Mechanic information should include:

- ID
- Name
- Specialty
- Created date

Examples of specialties:

```text
General Repair
AC Repair
Electrical
Engine
Tires
Diagnostics
```

### Required capabilities

- Create mechanic
- Get all mechanics
- Get mechanic by ID
- Update mechanic
- Delete mechanic
- View assigned jobs

---

# Service Jobs

A `ServiceJob` represents a vehicle currently receiving a service at the garage.

Each job must contain at minimum:

- ID
- Vehicle
- Mechanic
- Service type
- Description
- Status
- Created date
- Updated date

---

# Service Job Status

The backend must support the following status flow:

```text
RECEIVED
    ↓
IN_PROGRESS
    ↓
READY_FOR_PICKUP
    ↓
COMPLETED
```

The backend must prevent invalid status values.

For example:

```text
RECEIVED → IN_PROGRESS
IN_PROGRESS → READY_FOR_PICKUP
READY_FOR_PICKUP → COMPLETED
```

The implementation should handle invalid transitions appropriately.

---

# Service Job APIs

The backend must provide APIs for:

- Create service job
- List service jobs
- Get service job
- Update service job
- Delete service job
- Update job status
- Assign mechanic
- View jobs currently in workshop
- View jobs assigned to a mechanic
- View service history for a vehicle

Route naming is flexible.

Example:

```http
POST /api/jobs
GET /api/jobs
GET /api/jobs/{id}
PUT /api/jobs/{id}
DELETE /api/jobs/{id}
PATCH /api/jobs/{id}/status
PATCH /api/jobs/{id}/mechanic
GET /api/jobs/workshop
```

---

# Invoicing

The system must support invoice generation for completed service jobs.

An invoice must contain at minimum:

- ID
- Service job
- Parts cost
- Labor cost
- Subtotal
- VAT amount
- Total
- Currency
- Issued date

---

# Oman VAT

The backend must automatically calculate **5% VAT**.

The frontend/client must **not** provide the final VAT amount.

The backend should calculate:

```text
Subtotal = Parts Cost + Labor Cost

VAT = Subtotal × 5%

Total = Subtotal + VAT
```

### Example

```text
Parts Cost:       10.000 OMR
Labor Cost:       20.000 OMR
---------------------------
Subtotal:         30.000 OMR
VAT (5%):          1.500 OMR
---------------------------
Total:            31.500 OMR
```

The final amount must be represented in **OMR** and calculated to **3 decimal places**.

For languages/frameworks that support it, use an appropriate decimal/money type such as `BigDecimal` rather than floating-point arithmetic.

---

# Invoice Rules

The backend must enforce the following:

- An invoice can only be created for an existing service job
- The service job must be `COMPLETED`
- Parts cost cannot be negative
- Labor cost cannot be negative
- VAT must be calculated by the backend
- Total must be calculated by the backend
- A service job should not have multiple invoices
- Invoice amounts must use appropriate monetary precision
- Currency must be `OMR`

Example:

```http
POST /api/invoices/job/{jobId}
```

Request:

```json
{
  "partsCost": 10.0,
  "laborCost": 20.0
}
```

Response:

```json
{
  "id": 1,
  "jobId": 10,
  "partsCost": 10.0,
  "laborCost": 20.0,
  "subtotal": 30.0,
  "vatAmount": 1.5,
  "total": 31.5,
  "currency": "OMR"
}
```

---

# Dashboard / Garage Overview

The backend must provide an overview endpoint containing useful garage statistics.

Example:

```http
GET /api/dashboard
```

The response should include information such as:

```json
{
  "carsInGarage": 8,
  "receivedJobs": 2,
  "inProgressJobs": 4,
  "readyForPickupJobs": 2,
  "completedJobsToday": 12,
  "todayRevenue": 245.5
}
```

The values must be calculated from the actual database data.

---

# Required APIs

Route naming is flexible. The following capabilities must exist.

## Customer

```text
POST   /api/customers
GET    /api/customers
GET    /api/customers/{id}
PUT    /api/customers/{id}
DELETE /api/customers/{id}
GET    /api/customers/{id}/vehicles
```

---

## Vehicle

```text
POST   /api/vehicles
GET    /api/vehicles
GET    /api/vehicles/{id}
PUT    /api/vehicles/{id}
DELETE /api/vehicles/{id}
GET    /api/vehicles/{id}/history
```

---

## Mechanic

```text
POST   /api/mechanics
GET    /api/mechanics
GET    /api/mechanics/{id}
PUT    /api/mechanics/{id}
DELETE /api/mechanics/{id}
GET    /api/mechanics/{id}/jobs
```

---

## Service Jobs

```text
POST   /api/jobs
GET    /api/jobs
GET    /api/jobs/{id}
PUT    /api/jobs/{id}
DELETE /api/jobs/{id}
PATCH  /api/jobs/{id}/status
PATCH  /api/jobs/{id}/mechanic
GET    /api/jobs/workshop
```

---

## Invoices

```text
POST   /api/invoices/job/{jobId}
GET    /api/invoices
GET    /api/invoices/{id}
GET    /api/jobs/{jobId}/invoice
```

---

## Dashboard

```text
GET /api/dashboard
```

---

# Validation Requirements

All API input must be validated.

### Customer

- Name is required
- Name cannot be blank
- Phone number is required
- Phone number must have a valid format

### Vehicle

- Customer must exist
- Plate number is required
- Plate number must follow the selected Oman format
- Make is required
- Model is required
- Year is required
- Year must be reasonable

### Mechanic

- Name is required
- Specialty is required

### Service Job

- Vehicle must exist
- Service type is required
- Description is required
- Mechanic must exist when assigned
- Status must be valid

### Invoice

- Job must exist
- Job must be completed
- Parts cost cannot be negative
- Labor cost cannot be negative
- Duplicate invoice must be rejected

---

# Error Handling

The backend must return meaningful HTTP status codes.

Examples:

### 404 — Not Found

```json
{
  "status": 404,
  "message": "Vehicle not found"
}
```

### 400 — Validation Error

```json
{
  "status": 400,
  "message": "Invalid vehicle data",
  "errors": {
    "plateNumber": "Invalid Oman plate number"
  }
}
```

### 409 — Conflict

```json
{
  "status": 409,
  "message": "Invoice already exists for this job"
}
```

The exact implementation depends on the selected programming language and framework.

---

# Technical Requirements

## Backend Language

**Any backend programming language is allowed.**

Examples include:

- Java
- Go
- JavaScript
- TypeScript
- Python
- C#
- PHP
- Kotlin
- Ruby
- Rust
- or another suitable backend language

## Framework

Any suitable backend framework is allowed.

Examples:

```text
Java       → Spring Boot
Go         → Echo / Gin / Fiber
Node.js    → Express / NestJS / Fastify
Python     → FastAPI / Django / Flask
C#         → ASP.NET Core
PHP        → Laravel / Symfony
Kotlin     → Ktor / Spring Boot
Rust       → Axum / Actix
```

## Database

Any suitable database may be used:

- PostgreSQL
- MySQL
- SQLite
- SQL Server
- MongoDB
- Oracle
- H2
- or another appropriate database

> Choose a database that fits your selected backend technology and can be configured and demonstrated during the challenge.

---

# REST API Requirements

The backend should follow REST API principles.

APIs should:

- Use appropriate HTTP methods
- Return appropriate HTTP status codes
- Use JSON for requests/responses
- Validate input
- Handle errors properly
- Separate business logic from controllers/routes
- Use a database for persistent data

---

# Database Requirements

The database must contain the core entities:

```text
customers
vehicles
mechanics
service_jobs
invoices
```

The database should use appropriate:

- Primary keys
- Foreign keys
- Unique constraints
- Relationships
- Data types
- Indexes where appropriate

At minimum:

```text
vehicles.customer_id
        ↓
customers.id

service_jobs.vehicle_id
        ↓
vehicles.id

service_jobs.mechanic_id
        ↓
mechanics.id

invoices.job_id
        ↓
service_jobs.id
```

---

# Data Integrity

The backend must protect the consistency of the data.

Examples:

- A vehicle cannot belong to a non-existent customer
- A job cannot reference a non-existent vehicle
- A job cannot reference a non-existent mechanic
- An invoice cannot reference a non-existent job
- An invoice cannot be created for an incomplete job
- A job cannot have more than one invoice
- Negative invoice costs must be rejected

---

# Git Requirements

Git is required.

Trainees should make meaningful commits throughout the challenge.

Avoid submitting the entire project as one commit.

Recommended commit structure:

```text
Initial backend project setup

Create database entities

Implement Customer APIs

Implement Vehicle APIs

Implement Mechanic APIs

Implement Service Job APIs

Add job status management

Add mechanic assignment

Implement invoice calculation

Add Oman VAT calculation

Add validation and exception handling

Add dashboard APIs

Add API tests

Update README
```

Commit messages should clearly describe the implemented work.

---

# Testing Requirements

The core backend functionality must be tested.

At minimum, test:

### Customer

- Create customer
- Get customer
- Update customer
- Customer not found
- Invalid customer data

### Vehicle

- Create vehicle
- Invalid customer
- Invalid plate number
- Vehicle not found

### Mechanic

- Create mechanic
- Assign mechanic to job
- Invalid mechanic

### Service Job

- Create job
- Update status
- Invalid status
- Assign mechanic
- View workshop jobs

### Invoice

- Correct subtotal
- Correct 5% VAT
- Correct total
- Negative cost rejected
- Invoice for incomplete job rejected
- Duplicate invoice rejected

Testing can be performed using:

- Unit tests
- Integration tests
- Postman
- Insomnia
- Swagger/OpenAPI
- Another appropriate API testing tool

---

# Bonus Challenges

These features are optional and should only be attempted after completing the core requirements.

## 1. Search & Filtering

Add search functionality for:

- Customer name
- Phone number
- Vehicle plate number
- Vehicle make/model
- Job status
- Mechanic

Example:

```http
GET /api/vehicles?search=1234
```

```http
GET /api/jobs?status=IN_PROGRESS
```

---

## 2. Pagination

Add pagination to listing endpoints.

Example:

```http
GET /api/jobs?page=0&size=10
```

Response could contain:

```json
{
  "results": [],
  "total": 50,
  "page": 0,
  "size": 10
}
```

---

## 3. Revenue Reports

Add revenue reporting APIs.

Examples:

```text
GET /api/reports/revenue/daily
GET /api/reports/revenue/weekly
GET /api/reports/revenue/monthly
```

---

## 4. Service History

Provide a complete vehicle history showing:

```text
Vehicle
   ↓
Service Jobs
   ↓
Mechanics
   ↓
Services
   ↓
Invoices
```

---

## 5. Notifications

Create a notification system or mock notification when a vehicle reaches:

```text
READY_FOR_PICKUP
```

Example:

```json
{
  "vehiclePlate": "1234 A",
  "message": "Your vehicle is ready for pickup."
}
```

---

## 6. Authentication & Authorization

Add authentication with roles such as:

```text
ADMIN
STAFF
MECHANIC
```

Example permissions:

### Admin

- Manage everything
- View all customers
- View all vehicles
- Manage mechanics
- View all jobs
- View all invoices
- View dashboard

### Staff

- Manage customers
- Manage vehicles
- Create jobs
- Manage invoices
- View garage information

### Mechanic

- View assigned jobs
- Update assigned job status
- View vehicle/service information

---

## 7. Audit Logs

Track important actions such as:

- Customer creation
- Vehicle creation
- Job creation
- Job status changes
- Mechanic assignment
- Invoice creation
- Invoice updates

Example:

```text
Action: JOB_STATUS_UPDATED
Actor: 15
Target: ServiceJob
Target ID: 25
Timestamp: 2026-09-15 11:30
```

---

## 8. Docker

Dockerize the backend.

Provide:

```text
Dockerfile
docker-compose.yml
```

The application should be runnable with:

```bash
docker compose up
```

---

## 9. API Documentation

Provide Swagger/OpenAPI documentation.

The evaluator should be able to easily discover and test the APIs.

---

# Deliverables

Your submission must include:

- **Public GitHub repository**
- **Working backend API**
- **Database schema**
- **Database setup/migration scripts**
- **Seed/example data**
- **README.md**
- **API documentation**
- **Testing evidence**
- Meaningful Git commits

The README must explain:

- Project overview
- Technologies used
- Requirements
- Installation
- Environment variables
- Database configuration
- How to run the backend
- API endpoints
- Example requests
- Example responses
- VAT calculation
- Testing instructions

---

# Evaluation Criteria

| Criteria                            |   Weight |
| ----------------------------------- | -------: |
| API Functionality & End-to-End Flow |      30% |
| Business Logic & VAT Calculation    |      20% |
| Database Design & Data Integrity    |      15% |
| Code Quality & Architecture         |      15% |
| Validation & Exception Handling     |      10% |
| Testing                             |       5% |
| Git & Documentation                 |       5% |
| **Total**                           | **100%** |

---

# What Evaluators Will Look For

### Functionality

Does the complete workflow work?

```text
Customer
   ↓
Vehicle
   ↓
Service Job
   ↓
Mechanic
   ↓
Job Status
   ↓
Completed
   ↓
Invoice
   ↓
5% VAT
   ↓
Total OMR
```

### Code Quality

The evaluator will consider:

- Clean architecture
- Separation of concerns
- Good naming
- Reusable logic
- Proper database relationships
- Proper error handling
- Maintainable code
- Appropriate use of framework features

### Business Logic

Special attention will be given to:

- Job status flow
- Mechanic assignment
- Invoice generation
- VAT calculation
- OMR precision
- Data validation
- Data integrity

---

# Rules

1. Work individually unless the instructor announces a team format.
2. The challenge duration is **4 hours**.
3. Any backend programming language is allowed.
4. Any suitable backend framework is allowed.
5. Any suitable database is allowed.
6. Git and GitHub are required.
7. The repository must be public.
8. AI coding assistants are allowed.
9. You must understand and be able to explain your submitted code.
10. Do not submit a complete existing project copied from another source.
11. Core business logic must be implemented as part of your solution.
12. VAT must be calculated by the backend.
13. Invoice totals must not be hardcoded.
14. Meaningful Git commits are required.
15. Prioritize a working backend over optional features.

---

# 🏆 Final Goal

Build a backend that can successfully handle the complete garage workflow:

```text
                ┌──────────────┐
                │   Customer   │
                └──────┬───────┘
                       │
                       ▼
                ┌──────────────┐
                │    Vehicle   │
                └──────┬───────┘
                       │
                       ▼
                ┌──────────────┐
                │ Service Job  │
                └──────┬───────┘
                       │
                       ▼
                ┌──────────────┐
                │   Mechanic   │
                └──────┬───────┘
                       │
                       ▼
             ┌────────────────────┐
             │   Job Status Flow  │
             │                    │
             │ RECEIVED           │
             │      ↓             │
             │ IN_PROGRESS        │
             │      ↓             │
             │ READY_FOR_PICKUP   │
             │      ↓             │
             │ COMPLETED          │
             └─────────┬──────────┘
                       │
                       ▼
                ┌──────────────┐
                │   Invoice    │
                └──────┬───────┘
                       │
                       ▼
                ┌──────────────┐
                │ 5% Oman VAT  │
                └──────┬───────┘
                       │
                       ▼
                ┌──────────────┐
                │  Total (OMR) │
                └──────────────┘
```

**Build fast. Build clean. Build something a real garage could use.**

# 🚗🔧 CodeCraft  — Oman Edition

## Turn the garage workflow into a working backend.
