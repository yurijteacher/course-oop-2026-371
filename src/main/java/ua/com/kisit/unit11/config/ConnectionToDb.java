package ua.com.kisit.unit11.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionToDb {

//    private final String url = "jdbc:mysql://localhost:3306/course-oop-2026-371";
//    private final String name = "root";
//    private final String pass = "root1234";


    public Connection getConnection(String url, String name, String pass){

        Connection connection = null;

        try {
            connection = DriverManager.getConnection(url, name, pass);
            System.out.println("connection to Db!!");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


        return connection;
    }


}
