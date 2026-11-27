package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class DatabaseConnection {
    private static final String URL = System.getenv().getOrDefault(
            "INVENTORY_DB_URL",
            "jdbc:mysql://localhost:3306/inventory_db?serverTimezone=UTC");
    private static final String USER = System.getenv().getOrDefault(
            "INVENTORY_DB_USER", "root");
    private static final String PASSWORD = System.getenv().getOrDefault(
            "INVENTORY_DB_PASSWORD", "admin123");

    private DatabaseConnection() {
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
