                                    Constraints
Constraint in DBMS is a rule applied to a table or column to control what type of data can be stored in the database.

example code :-- 
CREATE DATABASE D1;
USE D1;

CREATE TABLE Employee (
    ids INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    phone_number VARCHAR(15) UNIQUE,
    salary DECIMAL(10,2) DEFAULT 0.00
);

INSERT INTO Employee (name, phone_number, salary)
VALUES ('Ram', '9912345454', 123.09);

SELECT * FROM Employee;