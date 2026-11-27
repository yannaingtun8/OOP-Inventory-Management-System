# Object-Oriented Inventory Management System (Java, Swing & MySQL)

A modular desktop inventory management application built in Java using Object-Oriented Programming (OOP) principles, a Java Swing graphical user interface, and a relational MySQL database connected via JDBC.

## Key Highlights & Architecture
- **OOP Inheritance & Encapsulation:** Designed a structured class hierarchy (`Item` base class with `PerishableItem` and `NonPerishableItem` subclasses) enforcing strict encapsulation and data validation.
- **Data Access Object (`InventoryDAO`) Pattern:** Separated database logic from the UI layer using JDBC prepared statements for reliable CRUD (Create, Read, Update, Delete) operations and data integrity.
- **Desktop GUI (`Java Swing`):** Built user-friendly forms for adding, updating, searching, and managing inventory records.
- **Relational Persistence (`MySQL`):** Structured database schema (`schema.sql`) supporting persistent stock tracking.

## Tech Stack
- **Language:** Java (JDK 17+)
- **GUI Framework:** Java Swing
- **Database & Connectivity:** MySQL, JDBC (`mysql-connector-j`)
- **IDE & Tools:** IntelliJ IDEA, MySQL Workbench

## How to Run Locally
1. Create a MySQL database (e.g., `inventory_db`) and run `schema.sql` in MySQL Workbench to create the required tables.
2. Open the project in **IntelliJ IDEA** and add the **MySQL Connector/J** `.jar` library to your project dependencies.
3. Update the database URL, username, and password in your database connection configuration.
4. Run `Main.java` to launch the desktop application.

