package com.madhu.servlet;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    private static final String url = "jdbc:mysql://localhost:3306/job_intelligence_platform";
    private static final String USER = "root";
    private static final String PASSWORD = "madhu";

    public static Connection getConnection() throws Exception{
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(url,USER,PASSWORD);
    }

}
