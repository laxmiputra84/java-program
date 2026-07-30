# Backend Day 2

# Topic
Introduction to API & HTTP Methods

---

# 1. What is Backend?

## Definition

Backend is the server-side part of an application. It handles business logic, database operations, authentication, and APIs.

## Kannada

Backend ಅಂದರೆ application ನ server-side ಭಾಗ. ಇದು data process ಮಾಡುತ್ತದೆ, database ಜೊತೆಗೆ ಕೆಲಸ ಮಾಡುತ್ತದೆ ಮತ್ತು client ಗೆ response ಕಳುಹಿಸುತ್ತದೆ.

---

# 2. What is Frontend?

## Definition

Frontend is the user interface that users can see and interact with.

## Kannada

Frontend ಅಂದರೆ user ನೋಡಬಹುದಾದ ಮತ್ತು ಬಳಸಬಹುದಾದ application ನ ಭಾಗ.

Examples

- Login Page
- Home Page
- Dashboard

---

# 3. What is API?

## Definition

API (Application Programming Interface) is a bridge that allows two applications to communicate with each other.

## Kannada

API ಅಂದರೆ Client ಮತ್ತು Server ನಡುವೆ communication ಮಾಡಲು ಸಹಾಯ ಮಾಡುವ bridge.

---

# 4. API Flow

User

↓

Frontend

↓

API

↓

Backend

↓

Database

↓

Backend

↓

API

↓

Frontend

↓

User

---

# 5. API Responsibilities

- Receive Request
- Process Request
- Connect Database
- Return Response

---

# 6. Client

## Definition

Client is the application that sends a request to the server.

Examples

- Web Browser
- Mobile App
- React App

---

# 7. Server

## Definition

Server receives requests, processes them, and returns responses.

Example

Flask Application

---

# 8. Request

## Definition

A request is data sent from the client to the server.

Example

POST /login

Body

{
"email":"abc@gmail.com",
"password":"123456"
}

---

# 9. Response

## Definition

A response is data returned by the server to the client.

Example

{
"message":"Login Successful"
}

---

# 10. Database

## Definition

Database stores application data.

Examples

- Users
- Products
- Orders
- Payments

---

# 11. JSON

## Definition

JSON (JavaScript Object Notation) is the standard format for sending and receiving data.

Example

{
"name":"Laxmiputra",
"email":"abc@gmail.com"
}

---

# 12. HTTP Methods

## GET

Purpose

Read Data

Example

GET /users

---

## POST

Purpose

Create Data

Example

POST /register

POST /login

---

## PUT

Purpose

Update Existing Data

Example

PUT /users/1

---

## DELETE

Purpose

Delete Data

Example

DELETE /users/1

---

# 13. HTTP Status Codes

200 OK

Request Successful

201 Created

Data Created Successfully

400 Bad Request

Invalid Input

401 Unauthorized

Login Failed

404 Not Found

Resource Not Found

500 Internal Server Error

Server Error

---

# 14. Backend Flow

Client

↓

Request

↓

API

↓

Validation

↓

Business Logic

↓

Database

↓

Response

↓

Client

---

# 15. Real Login Flow

User enters

↓

Email

↓

Password

↓

Frontend sends POST /login

↓

Backend receives request

↓

Check User

↓

Check Password

↓

Generate JWT Token

↓

Return Success Response

---

# Keywords

Backend

Frontend

API

Client

Server

Request

Response

Database

JSON

GET

POST

PUT

DELETE

Status Code