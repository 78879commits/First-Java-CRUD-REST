# First-Java-CRUD-REST

A Spring Boot CRUD application for managing **customers**, exposed through a REST API that uses JSON.

**Student ID:** 78879
**Partner (statistics endpoint):** 79835

## Technologies

- Java 17+
- Spring Boot 3 (Web, Data JPA, Validation)
- H2 database (stored in the `./data` folder)
- Maven

## Architecture

```
HTTP request (JSON)
      │
CustomerController / InfoController   ← REST endpoints, HTTP status codes
      │
CustomerService                       ← business logic, throws CustomerNotFoundException
      │
CustomerRepository (Spring Data JPA)  ← database access
      │
H2 database (table CUSTOMER)
```

`GlobalExceptionHandler` converts errors into JSON responses (`400 Bad Request`, `404 Not Found`).

## How to run

Requirements: JDK 17 or newer and Maven (or IntelliJ IDEA, which includes Maven).

```bash
git clone https://github.com/78879/First-Java-CRUD-REST.git
cd First-Java-CRUD-REST
mvn spring-boot:run
```

In IntelliJ IDEA: open the folder, wait for Maven to load, then run `FirstJavaCrudRestApplication`.

The application starts at **http://localhost:8080**. Three sample customers are added on the first start.

Run the automated tests:

```bash
mvn test
```

## API endpoints

| Method | Endpoint | Description | Success | Errors |
|---|---|---|---|---|
| GET | `/api/customers` | Return all customers | 200 | – |
| GET | `/api/customers/{id}` | Return a customer by ID | 200 | 404, 400 |
| GET | `/api/customers?name=John` | Filter by first or last name (case-insensitive, partial match) | 200 | – |
| POST | `/api/customers` | Create a customer | 201 | 400 |
| PUT | `/api/customers/{id}` | Update a customer | 200 | 400, 404 |
| DELETE | `/api/customers/{id}` | Delete a customer | 204 | 404 |
| GET | `/api/info` | Student ID, application name and version | 200 | – |
| GET | `/api/customers/statistics` | Total number of customers (added by partner) | 200 | – |

## Example requests

All requests are also in [`requests.http`](requests.http) (runnable in IntelliJ IDEA).

```bash
# All customers
curl http://localhost:8080/api/customers

# Filter by name
curl "http://localhost:8080/api/customers?name=John"

# Create
curl -X POST http://localhost:8080/api/customers \
  -H "Content-Type: application/json" \
  -d '{"firstName":"Maria","lastName":"Nowak","email":"maria.nowak@example.com"}'

# Update
curl -X PUT http://localhost:8080/api/customers/1 \
  -H "Content-Type: application/json" \
  -d '{"firstName":"John","lastName":"Smith","email":"john.new@example.com"}'

# Delete
curl -X DELETE http://localhost:8080/api/customers/3

# Info
curl http://localhost:8080/api/info
```

Example response for a missing customer (`GET /api/customers/999`, **404 Not Found**):

```json
{
  "timestamp": "2026-12-05T12:00:00",
  "status": 404,
  "error": "Not Found",
  "message": "Customer with id 999 not found"
}
```

## Screenshots

See the [`doc`](doc) folder:

- application running locally
- GET, POST, PUT and DELETE requests
- filtering customers
- error response (404 / 400)
- statistics endpoint

## Pull Requests

- Partner's PR merged into this repository (statistics endpoint): https://github.com/78879commits/First-Java-CRUD-REST/pull/1
- My PR merged into my partner's repository: https://github.com/78879commits/First-Java-CRUD-REST/pull/1
