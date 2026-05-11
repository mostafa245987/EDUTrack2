package com.academyflow.controllers;

import com.academyflow.services.FinanceService;
import com.academyflow.services.StudentService;
import com.academyflow.utils.SessionManager;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class DashboardController {
    @FXML private Label totalStudentsLabel;
    @FXML private Label revenueLabel;
    @FXML private Label usernameLabel;
    @FXML private StackPane contentArea;

    private final StudentService studentService = new StudentService();
    private final FinanceService financeService = new FinanceService();

    @FXML
    public void initialize() {
        if (SessionManager.getCurrentUser() != null) {
            usernameLabel.setText(SessionManager.getCurrentUser().getUsername());
        }
        updateStats();
        loadView("/fxml/overview.fxml");
    }

    private void updateStats() {
        // Run database calls in background to keep UI responsive
        new Thread(() -> {
            int students = studentService.getAllStudents().size();
            double revenue = financeService.getTotalRevenue();
            
            Platform.runLater(() -> {
                totalStudentsLabel.setText(String.valueOf(students));
                revenueLabel.setText(String.format("$%.2f", revenue));
            });
        }).start();
    }

    @FXML public void showOverview() { loadView("/fxml/overview.fxml"); }
    @FXML public void showStudents() { loadView("/fxml/students.fxml"); }
    @FXML public void showGroups() { loadView("/fxml/groups.fxml"); }
    @FXML public void showPayments() { loadView("/fxml/payments.fxml"); }

    @FXML
    public void handleLogout() {
        try {
            SessionManager.clearSession();
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/login.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) usernameLabel.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Academy Flow ERP - Login");
            stage.centerOnScreen();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void loadView(String fxmlPath) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource(fxmlPath));
            contentArea.getChildren().setAll(root);
        } catch (Exception e) {
            System.err.println("Error loading view: " + fxmlPath);
        }
    }
}
