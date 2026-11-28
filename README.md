# Java JDBC Practice

Three small Java programs that talk to a relational database through **plain JDBC**: a role lookup (the mini project), an insert from keyboard input, and a report. Written during Java full-stack training (2024) and cleaned up so they run on MySQL, Oracle or an in-memory H2 database.

## Programs

| Program | What it does | JDBC concepts |
|---|---|---|
| `UserTypeLookup` (mini project) | Finds a user's role (Student, Teaching Assistant, Professor) by user ID | `PreparedStatement` with a parameter, `ResultSet` |
| `AddEmployee` | Reads name, ID and salary from the keyboard and inserts a row | Parameterised `INSERT`, `executeUpdate`, input validation |
| `ListEmployees` | Prints all employees as a table | `Statement`, iterating a `ResultSet` |

All three share `Db.connect()`, which reads the connection details from environment variables, and use try-with-resources so connections always close.

## How a query flows

```mermaid
sequenceDiagram
    participant M as main()
    participant D as Db.connect()
    participant DB as Database
    M->>D: open connection
    D->>D: read DB_URL, DB_USER, DB_PASSWORD
    D->>DB: DriverManager.getConnection(...)
    M->>DB: prepareStatement("SELECT userType FROM users WHERE userID = ?")
    M->>DB: setString(1, userId) + executeQuery()
    DB-->>M: ResultSet
    M->>M: rs.next() ? userType : "No user"
    Note over M,DB: try-with-resources closes ResultSet, statement and connection
```

Using `?` placeholders instead of string concatenation keeps the queries safe from SQL injection.

## Run it

Requirements: Java 17+ and a JDBC driver jar for your database (MySQL Connector/J, Oracle ojdbc, or H2).

```bash
# 1. create the tables + sample rows
mysql -u root -p jdbc_practice < sql/schema.sql

# 2. tell the programs where the database is (PowerShell)
$env:DB_URL="jdbc:mysql://localhost:3306/jdbc_practice"
$env:DB_USER="root"
$env:DB_PASSWORD="your-password"

# 3. compile and run
javac -d out src/jdbcpractice/*.java
java -cp "out;mysql-connector-j.jar" jdbcpractice.UserTypeLookup TA1002
java -cp "out;mysql-connector-j.jar" jdbcpractice.ListEmployees
java -cp "out;mysql-connector-j.jar" jdbcpractice.AddEmployee
```

**No database installed?** Use H2 in memory. It loads `schema.sql` automatically:

```bash
$env:DB_URL="jdbc:h2:mem:t;DB_CLOSE_DELAY=-1;MODE=MySQL;INIT=RUNSCRIPT FROM 'sql/schema.sql'"
$env:DB_USER="sa"
java -cp "out;h2-2.2.224.jar" jdbcpractice.UserTypeLookup TA1002
```

Sample output:

```
User TA1002 is: Teaching Assistant

Name                     Salary
Anil                      45000
Divya                     52000
```

## Structure

```
src/jdbcpractice/
├── Db.java               # connection from environment variables
├── UserTypeLookup.java   # mini project: role lookup by ID
├── AddEmployee.java      # insert from keyboard input
└── ListEmployees.java    # report of all employees
sql/schema.sql            # users + employee tables with sample rows
```

## Tech stack

Java 17 · JDBC · MySQL / Oracle XE / H2
