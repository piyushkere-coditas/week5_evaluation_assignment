package com.coditas.jdbc.dbconnection;

import com.coditas.jdbc.exceptions.DBConnectionFailure;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Buildconnection {

    public static Connection startConnection() throws DBConnectionFailure {
        try {
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/tasks", "root", "root@123");
            System.out.println("Connection established...");
            return con;
        } catch (SQLException e) {
            throw new DBConnectionFailure("Failed to connect to database, "+e.getMessage());
        }
    }
}