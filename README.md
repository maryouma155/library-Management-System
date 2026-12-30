# Library Management System

A Java Swing desktop application for managing a library's books, users, and borrowing transactions. The application uses JDBC to connect to a MySQL or MariaDB database.

https://github.com/user-attachments/assets/90bdeb30-7a03-4967-83f3-9fd48d2d1c07


## Features

- Login with admin and regular-user roles
- Admin screens to add, update, and delete books and users, and manage transactions
- User screens to browse books, view their transactions, and update their profile
- Input validation and table-based views for books and transactions

## Architecture

The project separates its responsibilities into GUI, controller, data-access, and model packages:

```text
Admin_Gui / User_Gui -> Controller -> DAO -> MySQL
                               Models
```

The Swing GUI gathers user actions, controllers validate and coordinate them, and DAO implementations perform database operations. Model classes represent books, users, and transactions.

## Design Patterns

| Pattern | Implementation |
|---|---|
| DAO | Interfaces and implementations in `src/DAO/` separate database access from controllers. |
| Observer | `BookController` notifies registered observers after successful book additions, updates, and deletions. `ConsoleObserver` logs those events. |
| Factory | `BookFactory`, `UserFactory`, and `TransactionFactory` centralize creation of model objects. |
| Singleton-style shared state | `DatabaseConnection` uses a private constructor and `getInstance()` to share the database connection. `session.Session` separately stores the current user in static methods; it is not a Singleton instance. |
| Proxy | `BookProxy` implements `BookDAO`, delegates database operations to `BookDAOImpl`, and caches book data in memory. |
| Decorator | `BaseBook`, `BookWithPrice`, and `BookWithDiscount` compose additional book descriptions. The controller demonstrates these decorators by printing the result to the console. |

## Database

Run `database/schema.sql` to create the `library` database and its sample data. It defines:

- `users`: ID, username, password, and role
- `books`: ID, title, author, category, and copy count
- `transactions`: ID, user ID, book ID, and status, with foreign keys to users and books

The connection settings are currently in `src/DBConnection/DatabaseConnection.java`: `localhost:3307`, user `root`, and an empty password. Update these values to match your local MySQL/MariaDB setup.

## Running the Application

1. Run `database/schema.sql` using MySQL or MariaDB.
2. Add MySQL Connector/J to the project libraries.
3. Configure the database URL, username, and password in `DatabaseConnection.java`.
4. Open the project in an IDE such as NetBeans and run `library_management_system.Library_management_system`.

Sample logins: `admin` / `admin123`, `demo` / `demo123`.

## Known Limitations

- Sample and application passwords are stored as plain text.
- Borrowing does not check or update the number of available copies.
- The book cache is in memory and is scoped to the `BookProxy` instance.
- The supplied project archive does not include an `images` directory.
