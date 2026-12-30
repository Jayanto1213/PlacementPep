
package com.jdbc;

import java.sql.*;

public class Main {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/jdbc_learning";
        String username = System.getenv("DB_USERNAME");
        String password = System.getenv("DB_PASSWORD");

        String query = "INSERT INTO students (name,email,age) " +
                "VALUES ('Tanu','tk888@gmail.com',24)";

        if (username == null || password == null) {
            System.out.println("Database credentials are missing!");
            return;
        }

        try (
                Connection connection = DriverManager.getConnection(url, username, password);
                Statement statement = connection.createStatement()
        ) {

            int rowsAffected = statement.executeUpdate(query);
            System.out.println(rowsAffected + " student inserted successfully");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
