# Library Management System

A Java Swing desktop application for managing books, users and borrowing transactions, backed by MySQL.

## Features
- Login with two roles: admin and user
- Admin: add, update and delete books, users and transactions
- User: view books, view own transactions, update profile

## Tech Stack
Java, Swing (NetBeans GUI Builder), JDBC, MySQL / MariaDB

## Structure
GUI (`Admin_Gui`, `User_Gui`) → `Controller` → `DAO` → database, with `Models` for the data objects.

## Design Patterns
| Pattern | Where |
|---|---|
| DAO | `DAO` package |
| Singleton | `DatabaseConnection` |
| Simple Factory | `Factory` package |
| Proxy | `BookProxy` wraps `BookDAOImpl` with an in-memory cache |
| Observer | `BookController` notifies `ConsoleObserver` |
| Decorator | `DecoratorBooks` (console output demo) |

## Setup
1. Run `database/schema.sql` in MySQL (for example through phpMyAdmin in XAMPP).
2. The app connects to `localhost:3307` as `root` with an empty password. Change `DBConnection/DatabaseConnection.java` if your setup differs (MySQL's default port is 3306).
3. Add MySQL Connector/J to the project libraries.
4. Copy the `images` folder into `src/`.
5. Run `library_management_system.Library_management_system`.

Sample logins: `admin` / `admin123`, `demo` / `demo123`.

## Known Limitations
- Passwords are stored in plain text.
- Borrowing does not check or update the number of copies.
- The book cache lives only as long as the screen that created it.
