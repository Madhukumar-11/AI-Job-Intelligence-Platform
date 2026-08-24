package com.madhu.servlet;

import com.madhu.Service.UserService;
import com.madhu.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;

//Here we are Creating Authentication for login using username and password
//Also we are having Session to create new session for the user.
//It is used to directly login for a user instead of entering details again
// So that means "Session" is used to store the user's last login.
@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        UserService userService = new UserService();
        User user = userService.login(username,password);

        PrintWriter out = response.getWriter();
        if(user!=null){
            HttpSession session = request.getSession();
            session.setAttribute("user",user);
            out.println("Login Successful");
            out.println("Welcome " + user.getUsername());
            out.println("Your Role "+ user.getRole());
        }else{
            out.println("Login Failed");
        }
    }
}
