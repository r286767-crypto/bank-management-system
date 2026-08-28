# Bank Management System

## Description

The Bank Management System is a backend application developed using Spring Boot. It provides REST APIs to manage banks, accounts, and addresses and supports basic banking operations such as deposits, withdrawals, and money transfers.

The project follows a layered architecture using Controller, Service, Repository, Entity, DTO, Exception, and Enum packages.

## Features

### Bank Management
- Create a bank
- Retrieve all banks
- Retrieve a bank by ID
- Update bank details
- Delete a bank

### Account Management
- Create an account
- Retrieve all accounts
- Retrieve an account by ID
- Retrieve accounts by bank
- Retrieve accounts by account type
- Sort accounts
- Update account details
- Delete an account

### Address Management
- Create an address
- Retrieve address details
- Retrieve address by bank
- Update address details
- Delete an address

### Banking Operations
- Deposit money
- Withdraw money
- Transfer money between accounts

## Business Rules

- Deposit amount must be greater than 0.
- Withdrawal amount must be greater than 0.
- Withdrawal is allowed only when sufficient balance is available.
- Sender and receiver accounts must exist for a transfer.
- Sender and receiver accounts cannot be the same.


## Technologies Used

- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- PostgreSQL
- Maven
- REST API
- Postman
- Eclipse IDE

## Project Structure

```src/main/java
└── jsp.springboot.project
    ├── controller
    ├── dto
    ├── entity
    ├── enums
    ├── exception
    ├── repository
    └── service
```
    
Controller - Handles HTTP requests and exposes REST APIs.

Service - Contains the business logic of the application.

Repository - Handles database operations using Spring Data JPA.

Entity - Contains the database entity classes.

DTO - Contains Data Transfer Objects used for transferring data.

Exception - Contains custom exception handling classes.

Enum - Contains predefined enumeration values used in the application.

Database - PostgreSQL is used as the database for this project.

Database credentials are configured using environment variables and are not stored directly in the source code.

#How to Run
- Clone this repository.
- Create the required PostgreSQL database.
- Configure the database environment variables.
- Import the project into Eclipse.
- Update Maven dependencies.
- Run the Spring Boot application.
- Use Postman to test the REST APIs.
- API Testing

The REST APIs have been tested using Postman, including account management and banking operations such as deposit, withdrawal, and transfer.

#Future Enhancements
- JSP-based frontend
- User login and authentication
- Authorization
- Transaction history
- Improved user interface
- Additional validations
- Enhanced exception handling

##Author

Rakshitha

GitHub: r286767-crypto

    