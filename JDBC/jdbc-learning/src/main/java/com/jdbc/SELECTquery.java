package com.jdbc;

import java.sql.*;

public class SELECTquery {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/jdbc_learning";
        String username = System.getenv("DB_USERNAME");
String password = System.getenv("DB_PASSWORD");

String query = "SELECT * FROM students WHERE age > 23";
        if (username ==null||password==null){
            System.out.println("Database Credential is wrong");
            return;
        }
        try(
                Connection connection = DriverManager.getConnection(url,username,password);
                Statement statement = connection.createStatement();
                ResultSet resultSet = statement.executeQuery(query);
                ){
            while (resultSet.next()){
                int id =resultSet.getInt("Id");
                String name = resultSet.getString("name");
                String email = resultSet.getString("email");
                int age = resultSet.getInt("age");

                System.out.println("ID : "+id);
                System.out.println("Name : "+name);
                System.out.println("Email : "+email);
                System.out.println("Age : "+age);
            }
        }
        catch (SQLException e){
            e.printStackTrace();
        }
    }
}
