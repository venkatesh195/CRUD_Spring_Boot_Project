# User Management REST API

A professional, scalable RESTful API built with Spring Boot to perform CRUD operations on user data. This project demonstrates knowledge of 3-tier architecture, database persistence with MySQL, and modern Java development practices.

##  Tech Stack
* **Java:** 17+
* **Framework:** Spring Boot 3
* **Persistence:** Spring Data JPA (Hibernate)
* **Database:** MySQL
* **Tools:** Lombok, Maven, Postman, Git

##  Key Features
* **CRUD Functionality:** Create, Read, Update, and Delete user records.
* **Architecture:** Implemented 3-Tier Architecture (Controller -> Service -> Repository) for clean separation of concerns.
* **Data Persistence:** Integrated MySQL for permanent storage instead of in-memory H2.
* **Code Efficiency:** Used Lombok to minimize boilerplate code (Getters/Setters/Constructors).
* **API Testing:** Validated all endpoints using Postman.

##  System Architecture


##  API Endpoints
| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `POST` | `/users/add` | Add a new user (JSON body) |
| `GET` | `/users/all` | Fetch all user records |
| `DELETE` | `/users/delete/{id}` | Remove a user by ID |

##  How to Run
1. Clone the repository.
2. Update `application.properties` with your MySQL credentials.
3. Run the application using `mvn spring-boot:run`.
