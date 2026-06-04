# JSONPlaceholder API Tests

API test automation project for JSONPlaceholder REST service.

## Tech Stack

- Java 25
- Maven
- JUnit 5
- Rest Assured
- Jackson Databind

## Tested Routes

- GET /posts/{id}
- GET /comments?postId={id}

## Test Coverage

Positive and negative API tests:
- status code validation
- response body validation
- DTO deserialization
- field value checks
- empty response checks

## Project Structure

core - base API configuration  
domain - response DTO classes  
tests - API test classes

## How to Run

```bash
mvn clean test