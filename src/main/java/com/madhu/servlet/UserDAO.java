package com.madhu.servlet;

import com.madhu.model.User;
import com.madhu.servlet.DBConnection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserDAO {
    private Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return java.sql.DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/job_intelligence_platform",
                "root",
                "madhu");
    };

public User login(String username, String password){
    String sql = "SELECT * FROM users WHERE username = ? AND password = ?";

    try{
        Connection connection = DBConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql);

        statement.setString(1,username);
        statement.setString(2,password);

        ResultSet resultSet = statement.executeQuery();
        if(resultSet.next()){
           return new User(
                   resultSet.getInt("id"),
                   resultSet.getString("username"),
                   resultSet.getString("password"),
                   resultSet.getString("role")
           );
        }
        resultSet.close();
        statement.close();
        connection.close();
    }catch(Exception e){
        e.printStackTrace();
    }
    return null;
    }
}

