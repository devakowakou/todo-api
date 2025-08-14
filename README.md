# Task Management API

This is a simple Task Management application built with Java, Spring Boot, and Maven. The project provides a RESTful API to perform CRUD (Create, Read, Update, Delete) operations on tasks.

## Features

- Create a new task
- Retrieve all tasks or a specific task
- Update an existing task
- Delete a task

## Technologies

- Java
- Spring Boot
- Maven

## Getting Started

### Prerequisites

- Java 17 or higher
- Maven

### Running the Application

1. Clone the repository: git clone 

2. Build and run the application:
3. The API will be available at `http://localhost:8080`.

## API Endpoints

| Method | Endpoint         | Description         |
|--------|------------------|---------------------|
| GET    | /tasks           | Get all tasks       |
| GET    | /tasks/{id}      | Get task by ID      |
| POST   | /tasks           | Create a new task   |
| PUT    | /tasks/{id}      | Update a task       |
| DELETE | /tasks/{id}      | Delete a task       |

## License

This project is licensed under the MIT License.