# Banking Application

A RESTful Banking Application built with Java and Spring Boot. This project demonstrates backend development fundamentals, REST API design, database integration, and layered application architecture.

## Technologies Used

- Java 25
- Spring Boot 4.0.1
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- Lombok
- Eclipse IDE
- Postman

## Features

- Create a bank account
- Retrieve all bank accounts
- Retrieve an individual account by ID
- Update account information
- Delete a bank account
- Persist account information using MySQL
- Separate controller, service, repository, entity, DTO, and mapper layers

## REST API Endpoints

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/api/accounts` | Create an account |
| GET | `/api/accounts` | Retrieve all accounts |
| GET | `/api/accounts/{id}` | Retrieve an account by ID |
| PUT | `/api/accounts/{id}` | Update an account |
| DELETE | `/api/accounts/{id}` | Delete an account |

## Application Architecture

The application follows a layered architecture:

1. **Controller:** Handles incoming HTTP requests and API responses.
2. **Service:** Contains application business logic.
3. **Repository:** Handles database operations through Spring Data JPA.
4. **Entity:** Represents account data stored in MySQL.
5. **DTO:** Transfers account information between application layers and API clients.
6. **Mapper:** Converts between DTOs and entities.

## Running the Application

1. Clone this repository.
2. Open the project in Eclipse or another Java IDE.
3. Configure your MySQL database.
4. Update your local database configuration.
5. Run the `BankingApp.java` application.
6. Use Postman to test the REST API endpoints.

## Future Improvements

- Implement input validation.
- Replace `double` with `BigDecimal` for financial calculations.
- Add custom exception handling.
- Implement Spring Security authentication and authorization.
- Add unit and integration tests.
- Develop a frontend interface.

## Project Status

Core CRUD functionality has been implemented and tested using Postman.
