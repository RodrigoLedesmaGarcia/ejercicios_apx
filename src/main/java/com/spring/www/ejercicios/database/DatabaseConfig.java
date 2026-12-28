package com.spring.www.ejercicios.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConfig {

    private static final String URL = "jdbc:mysql://localhost:3306/mini_apx_batch";

    private static final String USER = "root";

    private static final String PASSWORD = "12345";

    public static Connection getConnection() throws SQLException {

        if (USER == null || PASSWORD == null) {
            throw new SQLException("Configura las variables DB_USER y DB_PASSWORD");
        }

        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}