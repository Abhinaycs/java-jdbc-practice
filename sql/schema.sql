-- Tables and sample rows used by the programs (MySQL syntax; works on Oracle with VARCHAR2/NUMBER)
CREATE TABLE IF NOT EXISTS users (
    userID   VARCHAR(10) PRIMARY KEY,
    name     VARCHAR(50) NOT NULL,
    userType VARCHAR(30) NOT NULL
);
INSERT INTO users VALUES ('TA1002', 'Kiran', 'Teaching Assistant'),
                         ('ST2001', 'Meena', 'Student'),
                         ('PR3001', 'Dr. Rao', 'Professor');

CREATE TABLE IF NOT EXISTS employee (
    name   VARCHAR(50) NOT NULL,
    id     INT PRIMARY KEY,
    salary INT NOT NULL
);
INSERT INTO employee VALUES ('Anil', 101, 45000), ('Divya', 102, 52000);
