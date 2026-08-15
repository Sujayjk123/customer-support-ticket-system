# Customer Support Ticketing System

A role-based customer support ticketing system built with **Spring Boot**, **Spring Security**, **JWT authentication**, and **MySQL**. Modeled on real helpdesk workflows (similar to Zendesk/Freshdesk), it supports three distinct user roles — Customer, Agent, and Admin — each with different permissions.

> **Status:** In active development. Core authentication and the ticket creation/assignment workflow are complete. Comment threads, row-level access filtering, and Swagger documentation are in progress.

## Features

- **JWT-based authentication** — stateless login/register with BCrypt password hashing
- **Role-based access control** — Customer, Agent, and Admin roles enforced via Spring Security (`@PreAuthorize`)
- **Ticket lifecycle workflow**
  - Customers raise tickets
  - Admins assign tickets to agents
  - Status transitions (Open → In Progress) handled automatically
- **Relational data model** — Users, Tickets, and Comments with proper foreign key relationships (including dual `createdBy`/`assignedTo` references to the same `User` table)

## Tech Stack

| Layer | Technology |
|---|---|
| Language | Java 17 |
| Framework | Spring Boot, Spring Security, Spring Data JPA |
| Auth | JWT (JJWT), BCrypt |
| Database | MySQL |
| Build Tool | Maven |

## Roles & Permissions

| Role | Can do |
|---|---|
| **Customer** | Register, log in, raise tickets, view their own tickets |
| **Agent** | View/update tickets assigned to them |
| **Admin** | View all tickets, assign tickets to agents |

## Getting Started

### Prerequisites
- Java 17+
- Maven
- MySQL (running locally)

### Setup

1. Clone the repo:
   ```bash
   git clone https://github.com/Sujayjk123/customer-support-ticket-system.git
   cd customer-support-ticket-system
   ```

2. Create the MySQL database and tables (see `schema.sql` if included, or run the `CREATE TABLE` statements for `users`, `tickets`, and `comments`).

3. Copy the example config and fill in your own values:
   ```bash
   cp src/main/resources/application.properties.example src/main/resources/application.properties
   ```
   Then edit `application.properties` with your actual MySQL password and a JWT secret (32+ characters).

4. Run the app:
   ```bash
   ./mvnw spring-boot:run
   ```
   The API will be available at `http://localhost:8080`.

## API Endpoints

| Method | Endpoint | Access | Description |
|---|---|---|---|
| POST | `/register` | Public | Register a new user |
| POST | `/login` | Public | Log in, returns a JWT token |
| POST | `/tickets` | Customer | Create a new ticket |
| PATCH | `/tickets/{ticketId}/assign/{agentId}` | Admin | Assign a ticket to an agent |

For protected endpoints, include the JWT in the request header:
```
Authorization: Bearer <your-token>
```

## Roadmap

- [ ] Comment threads on tickets (internal vs. customer-visible)
- [ ] Row-level filtering (customers see only their own tickets, agents see only assigned tickets)
- [ ] Ticket status update endpoint (Agent)
- [ ] Swagger/OpenAPI documentation
- [ ] Dockerize and deploy

## Author

**Sujay J K**
[GitHub](https://github.com/Sujayjk123)
