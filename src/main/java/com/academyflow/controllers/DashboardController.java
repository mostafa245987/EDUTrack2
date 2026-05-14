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
    @FXML private Label activeGroupsLabel;
    @FXML private Label revenueLabel;
    @FXML private Label usernameLabel;
    @FXML private StackPane contentArea;

    private final StudentService studentService = new StudentService();
    private final FinanceService financeService = new FinanceService();
    private final com.academyflow.services.GroupService groupService = new com.academyflow.services.GroupService();

    @FXML
    public void initialize() {
        try {
            if (SessionManager.getCurrentUser() != null) {
                usernameLabel.setText(SessionManager.getCurrentUser().getUsername());
            }
            updateStats();
            loadView("/fxml/overview.fxml");
        } catch (Exception e) {
            e.printStackTrace();
            showAlert("Initialization Error", "Dashboard failed to initialize: " + e.getMessage());
        }
    }

    @FXML
    public void handleRefresh() {
        updateStats();
    }

    private void updateStats() {
        // Run database calls in background to keep UI responsive
        new Thread(() -> {
            try {
                int students = studentService.getAllStudents().size();
                int groups = groupService.getAllGroups().size();
                double revenue = financeService.getTotalRevenue();
                
                Platform.runLater(() -> {
                    totalStudentsLabel.setText(String.valueOf(students));
                    if (activeGroupsLabel != null) {
                        activeGroupsLabel.setText(String.valueOf(groups));
                    }
                    revenueLabel.setText(String.format("$%.2f", revenue));
                });
            } catch (Exception e) {
                e.printStackTrace();
            }
        }).start();
    }

    @FXML public void showOverview() { loadView("/fxml/overview.fxml"); }
    @FXML public void showStudents() { loadView("/fxml/students.fxml"); }
    @FXML public void showGroups() { loadView("/fxml/groups.fxml"); }
    @FXML public void showPayments() { loadView("/fxml/payments.fxml"); }
    @FXML public void showAttendance() { loadView("/fxml/attendance.fxml"); }

    @FXML
    public void handleLogout() {
        try {
            SessionManager.clearSession();
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/login.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) usernameLabel.getScene().getWindow();
            Scene scene = new Scene(root);
            scene.getStylesheets().add(getClass().getResource("/css/styles.css").toExternalForm());
            stage.setScene(scene);
            stage.setTitle("Academy Flow ERP - Login");
            stage.centerOnScreen();
        } catch (Exception e) {
            e.printStackTrace();
            showAlert("Logout Error", "Failed to logout: " + e.getMessage());
        }
    }

    private void loadView(String fxmlPath) {
        try {
            var resource = getClass().getResource(fxmlPath);
            if (resource == null) {
                throw new RuntimeException("FXML resource not found: " + fxmlPath);
            }
            Parent root = FXMLLoader.load(resource);
            contentArea.getChildren().setAll(root);
        } catch (Exception e) {
            e.printStackTrace();
            showAlert("Load View Error", "Could not load view: " + fxmlPath + "\nError: " + e.getMessage());
        }
    }

    private void showAlert(String title, String content) {
        Platform.runLater(() -> {
            javafx.scene.control.Alert alert = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.ERROR);
            alert.setTitle(title);
            alert.setHeaderText(null);
            alert.setContentText(content);
            alert.showAndWait();
        });
    }
}
