# Person Management System Backend

This project is a Spring Boot backend for a person management system. It uses Spring Data JPA to connect to a MySQL database and exposes REST APIs to manage person records.

## Features
- Add a new person
- Get all persons
- Get a person by ID
- Update a person
- Delete a person

## Tech Stack
- Java
- Spring Boot
- Spring Web
- Spring Data JPA
- MySQL
- Maven

## Project Structure
```text
springjpapractice/
├── crud/
│   └── src/
│       ├── main/
│       │   ├── java/
│       │   │   └── com/jpapractice/crud/
│       │   │       ├── controller/
│       │   │       │   └── PersonController.java
│       │   │       ├── entity/
│       │   │       │   └── Person.java
│       │   │       ├── repository/
│       │   │       │   └── PersonRepository.java
│       │   │       ├── service/
│       │   │       │   ├── PersonService.java
│       │   │       │   └── PersonServiceImpl.java
│       │   │       └── CrudApplication.java
│       │   └── resources/
│       │       └── application.properties
│       └── test/
├── pom.xml
├── README.md
└── .gitignore
```

## Prerequisites
- Java 17 or later
- Maven
- MySQL installed and running

## MySQL Configuration
Update `src/main/resources/application.properties` with your database settings:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/person_management
spring.datasource.username=root
spring.datasource.password=your_password
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQL8Dialect

server.port=8080
```

Create the database:

```sql
CREATE DATABASE person_management;
```

## Run the Application
From the project root, run:

```bash
mvn spring-boot:run
```

The app will start on:

```text
http://localhost:5000
```

## API Endpoints

### Get all persons
```http
GET /persons/all
```

### Get person by ID
```http
GET /persons/{pid}
```

### Create person
```http
POST /persons
```

Request body example:
```json
{
  "name": "Curry Barker",
  "age":29,
  "gender": "Male
}
```

### Update person
```http
PUT /persons/{id}
```

### Delete person
```http
DELETE /persons/{pid}
```

## Notes
- The controller uses `@CrossOrigin(origins = "*")` to allow requests from different frontend domains.
- This backend is suitable for use with a frontend application such as Angular, React, or another client app.

