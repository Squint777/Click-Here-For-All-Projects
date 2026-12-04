# Backend (Express + MySQL)

## Project structure

```
src/
  server.js
```

## What the file does

- `src/server.js`: Contains everything in one place:
  - Express setup
  - MySQL connection pool
  - `GET /` health route
  - `GET /users` and `POST /users`
  - 404 handler
  - server startup

## Setup

1. Copy `.env.example` to `.env`.
2. Update DB credentials in `.env`.
3. Ensure MySQL has a database and users table:

```sql
CREATE DATABASE IF NOT EXISTS appdb;
USE appdb;
CREATE TABLE IF NOT EXISTS users (
  id INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(100) NOT NULL
);
```

## Run

```bash
npm start
```

## Test endpoints

- `GET /` -> health check
- `GET /users` -> list users
- `POST /users` with JSON body:

```json
{ "name": "Ali" }
```
