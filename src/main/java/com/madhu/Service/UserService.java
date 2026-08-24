package com.madhu.Service;

import com.madhu.model.User;
import com.madhu.servlet.UserDAO;

public class UserService {
    private UserDAO userDAO;
    public UserService() {
        userDAO = new UserDAO();
    }

//    User user = new User();

    public User login(String username, String password){
        if(username == null || username.isEmpty()){
            return null;
        }
        if(password == null || password.isBlank()){
            return null;
        }
        return userDAO.login(username, password);
    }
}
