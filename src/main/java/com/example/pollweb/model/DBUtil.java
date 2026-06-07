package com.example.pollweb.model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLDataException;
import java.sql.SQLException;

public class DBUtil {

    //로컬 mysql연결정보
    private static final String URL =
            "jdbc:mysql://localhost:3306/poll_db?serverTimezone=Asia/Seoul&characterEncoding=UTF-8";

    private static final String USER="root";
    private static final String PASSWORD="abc123";

    static{
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("MySQL JDBC Driver loaded.");
        }catch(ClassNotFoundException e){
            throw new RuntimeException("MySQL JDBC Driver not found.", e);
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL,USER,PASSWORD);
    }
}
