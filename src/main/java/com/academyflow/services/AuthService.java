package com.academyflow.services;

import com.academyflow.dao.UserDAO;
import com.academyflow.models.User;
import com.academyflow.utils.SessionManager;
import java.util.Optional;

public class AuthService {
    private final UserDAO userDAO;

    public AuthService() {
        this.userDAO = new UserDAO();
    }

    public boolean login(String username, String password) {
        System.out.println("AuthService: Checking credentials for " + username);
        Optional<User> userOpt = userDAO.findByUsername(username);
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            System.out.println("AuthService: User found. Comparing passwords...");
            // In a real app, use BCrypt. For this project, simple comparison.
            if (user.getPassword().equals(password)) {
                System.out.println("AuthService: Password match. Setting session.");
                SessionManager.setCurrentUser(user);
                return true;
            } else {
                System.out.println("AuthService: Password mismatch.");
            }
        } else {
            System.out.println("AuthService: User not found in database.");
        }
        return false;
    }

    public boolean signUp(String username, String password) {
        System.out.println("AuthService: Attempting to sign up " + username);
        if (userDAO.findByUsername(username).isPresent()) {
            System.out.println("AuthService: Username already exists.");
            return false;
        }
        User newUser = new User(0, username, password, com.academyflow.enums.UserRole.ADMIN);
        if (userDAO.save(newUser)) {
            System.out.println("AuthService: User registered successfully. Setting session.");
            SessionManager.setCurrentUser(userDAO.findByUsername(username).get());
            return true;
        }
        return false;
    }

    public void logout() {
        SessionManager.clearSession();
    }
}
