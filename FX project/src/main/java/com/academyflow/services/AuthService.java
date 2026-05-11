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
        Optional<User> userOpt = userDAO.findByUsername(username);
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            // In a real app, use BCrypt. For this project, simple comparison.
            if (user.getPassword().equals(password)) {
                SessionManager.setCurrentUser(user);
                return true;
            }
        }
        return false;
    }

    public void logout() {
        SessionManager.clearSession();
    }
}
