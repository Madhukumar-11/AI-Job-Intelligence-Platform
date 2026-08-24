package com.madhu.servlet;


import com.madhu.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;

//Instead of same user login again we use here session to check if there is existing session
//so if its there then it directly login without entering username and password
//else user must have to login again
@WebServlet("/protected")
public class ProtectedServlet extends HttpServlet {
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        PrintWriter out = response.getWriter();
        if(session == null){
            out.println("Access denied. Please login again.");
            return;
        }
        User user = (User)session.getAttribute("user");
        if(user == null){
            out.println("Access denied. Please login again.");
        }
        out.println("Welcome "+user.getUsername());
        out.println("Your Role " + user.getRole());
        out.println("Your are Logged in");
    }
}
