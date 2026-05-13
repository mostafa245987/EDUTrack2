package com.academyflow.controllers;

import com.academyflow.services.AuthService;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class LoginController {
    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private Label errorLabel;

    private final AuthService authService = new AuthService();

    @FXML
    public void handleLogin() {
        String username = usernameField.getText();
        String password = passwordField.getText();

        System.out.println("Login attempt for user: " + username);

        try {
            if (authService.login(username, password)) {
                System.out.println("Authentication successful. Loading dashboard...");
                loadMainDashboard();
            } else {
                System.out.println("Authentication failed.");
                errorLabel.setText("Invalid username or password");
            }
        } catch (Exception e) {
            e.printStackTrace();
            showAlert("Login Error", "An unexpected error occurred during login: " + e.getMessage());
        }
    }

    @FXML
    public void handleSignUp() {
        String username = usernameField.getText();
        String password = passwordField.getText();

        if (username == null || username.trim().isEmpty() || password == null || password.trim().isEmpty()) {
            errorLabel.setText("Username and password cannot be empty");
            return;
        }

        try {
            if (authService.signUp(username, password)) {
                System.out.println("Registration successful. Loading dashboard...");
                loadMainDashboard();
            } else {
                errorLabel.setText("Username already exists");
            }
        } catch (Exception e) {
            e.printStackTrace();
            showAlert("Sign Up Error", "An unexpected error occurred during sign up: " + e.getMessage());
        }
    }

    private void loadMainDashboard() {
        try {
            String fxmlPath = "/fxml/dashboard.fxml";
            var resource = getClass().getResource(fxmlPath);
            if (resource == null) {
                throw new RuntimeException("Could not find FXML file: " + fxmlPath);
            }

            FXMLLoader loader = new FXMLLoader(resource);
            Parent root = loader.load();
            
            Scene scene = new Scene(root);
            // Re-apply the stylesheet to the new scene
            String cssPath = "/css/styles.css";
            var cssResource = getClass().getResource(cssPath);
            if (cssResource != null) {
                scene.getStylesheets().add(cssResource.toExternalForm());
            }

            Stage stage = (Stage) usernameField.getScene().getWindow();
            stage.setScene(scene);
            stage.setTitle("Academy Flow ERP - Dashboard");
            stage.setResizable(true);
            stage.setMaximized(true);
            stage.show();
            
            System.out.println("Dashboard loaded successfully.");
        } catch (Exception e) {
            e.printStackTrace();
            showAlert("System Error", "Failed to load dashboard: " + e.getMessage());
        }
    }

    private void showAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}
