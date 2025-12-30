package com.example.portmanagementsystem.db;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String url =
            "jdbc:sqlserver://DESKTOP-KVFBHFK\\SQLEXPRESS;"
            + "databaseName=PortManagementSystemDb;"
            + "encrypt=false;"
            + "trustServerCertificate=true;";

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(url);
        } catch (SQLException e) {
            throw new RuntimeException("فشل الاتصال بقاعدة البيانات", e);
        }
    }

}

