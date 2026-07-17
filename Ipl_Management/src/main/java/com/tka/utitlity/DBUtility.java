package com.tka.utitlity;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBUtility {

    private static String driver = "com.mysql.cj.jdbc.Driver";
    private static String url = "jdbc:mysql://localhost:3306/adv_java_433";
    private static String username = "root";
    private static String password = "root123";

    public static Connection getConnection() {

        Connection conn = null;

        try {

            Class.forName(driver);

            conn = DriverManager.getConnection(url, username, password);

        } catch (Exception e) {

            e.printStackTrace();
        }

        return conn;
    }
}