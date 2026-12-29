-- Schema reconstructed from the queries used by the application.
-- Sample data only. Passwords are stored in plain text (see README).
CREATE DATABASE IF NOT EXISTS library;
USE library;

CREATE TABLE users (
    id       INT PRIMARY KEY,
    username VARCHAR(50)  NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    role     VARCHAR(10)  NOT NULL
);

CREATE TABLE books (
    id       INT PRIMARY KEY,
    title    VARCHAR(150) NOT NULL,
    author   VARCHAR(100) NOT NULL,
    category VARCHAR(50)  NOT NULL,
    copies   INT          NOT NULL
);

CREATE TABLE transactions (
    id      INT PRIMARY KEY,
    user_id INT NOT NULL,
    book_id INT NOT NULL,
    status  VARCHAR(10) NOT NULL,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (book_id) REFERENCES books(id) ON DELETE CASCADE
);

INSERT INTO users VALUES (1, 'admin', 'admin123', 'admin'), (2, 'demo', 'demo123', 'user');
INSERT INTO books VALUES (1, 'Sample Java Book', 'Sample Author', 'Programming', 3),
                         (2, 'Sample SQL Book', 'Sample Author', 'Databases', 2);
INSERT INTO transactions VALUES (1, 2, 1, 'Borrowed');
