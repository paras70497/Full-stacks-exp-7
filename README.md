# Experiment 7: Role-Based Authorization (RBAC) in Spring Boot

**Name:** Paras  
**UID:** 23BAI70497  

## Overview
This project demonstrates how to implement Role-Based Access Control (RBAC) in a Spring Boot application using Spring Security. It includes authentication, authorization, and secured RESTful endpoints tested with Postman.

## Technologies Used
- Java 17
- Spring Boot 3.2.3
- Spring Security
- Spring Data JPA
- H2 Database
- Maven

## Database Users
| Username | Password   | Role       |
|----------|------------|------------|
| user1    | user123    | ROLE_USER  |
| admin1   | admin123   | ROLE_ADMIN |

*(Passwords are securely hashed using BCrypt in the database)*

## Endpoints
| Endpoint | Method | Role Required | Description |
|----------|--------|--------------|-------------|
| `/api/public/hello` | GET | None (Public) | Accessible to everyone |
| `/api/user/profile` | GET | USER, ADMIN | Accessible to authenticated users and admins |
| `/api/admin/dashboard` | GET | ADMIN | Accessible only to admins |

## Testing with Postman
1. **Public Endpoint**: Send a GET request to `http://localhost:8080/api/public/hello`. No auth required.
2. **User Endpoint (Success)**: Send a GET request to `http://localhost:8080/api/user/profile`. Use Basic Auth with `user1`:`user123`. (200 OK)
3. **Admin Endpoint (Success)**: Send a GET request to `http://localhost:8080/api/admin/dashboard`. Use Basic Auth with `admin1`:`admin123`. (200 OK)
4. **Access Denied (Forbidden)**: Send a GET request to `http://localhost:8080/api/admin/dashboard`. Use Basic Auth with `user1`:`user123`. (403 Forbidden)
5. **Unauthorized**: Send a GET request to `http://localhost:8080/api/user/profile` with NO auth. (401 Unauthorized)

## Screenshots
Here is the evidence of tests fulfilling the submission requirements:

### Public Access
![Public Access](screenshots/Screenshot%202026-04-05%20100915.png)

### User Endpoint (Success)
![User Endpoint (Success)](screenshots/Screenshot%202026-04-05%20100946.png)

### User Accessing Admin (Forbidden)
![User Accessing Admin (Forbidden)](screenshots/Screenshot%202026-04-05%20101003.png)

### Admin Endpoint (Success)
![Admin Endpoint (Success)](screenshots/Screenshot%202026-04-05%20101019.png)

### No Auth (Unauthorized)
![No Auth (Unauthorized)](screenshots/Screenshot%202026-04-05%20101038.png)

