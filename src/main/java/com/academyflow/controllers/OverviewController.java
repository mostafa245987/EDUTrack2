package com.academyflow.controllers;

import javafx.fxml.FXML;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.XYChart;
import com.academyflow.services.FinanceService;
import com.academyflow.services.StudentService;
import java.time.LocalDate;
import java.time.Month;
import java.time.format.TextStyle;
import java.util.Locale;

public class OverviewController {
    @FXML private LineChart<String, Number> revenueChart;
    @FXML private BarChart<String, Number> studentChart;

    private final FinanceService financeService = new FinanceService();
    private final StudentService studentService = new StudentService();

    @FXML
    public void initialize() {
        populateCharts();
    }

    private void populateCharts() {
        // Data for Revenue Flow
        XYChart.Series<String, Number> revenueSeries = new XYChart.Series<>();
        double[] monthlyRevenue = new double[6];
        LocalDate now = LocalDate.now();
        
        financeService.getAllPayments().stream()
                .filter(p -> p.getStatus().name().equals("PAID"))
                .forEach(p -> {
                    LocalDate d = p.getDueDate();
                    if (d != null && d.isAfter(now.minusMonths(6))) {
                        int diff = (int) java.time.temporal.ChronoUnit.MONTHS.between(d.withDayOfMonth(1), now.withDayOfMonth(1));
                        if (diff >= 0 && diff < 6) {
                            monthlyRevenue[5 - diff] += p.getAmount();
                        }
                    }
                });

        for (int i = 5; i >= 0; i--) {
            Month month = now.minusMonths(i).getMonth();
            String monthName = month.getDisplayName(TextStyle.SHORT, Locale.ENGLISH);
            revenueSeries.getData().add(new XYChart.Data<>(monthName, monthlyRevenue[5 - i]));
        }
        revenueChart.getData().add(revenueSeries);

        // Data for Student Growth
        XYChart.Series<String, Number> studentSeries = new XYChart.Series<>();
        int[] weeklyStudents = new int[4];
        
        studentService.getAllStudents().forEach(s -> {
            LocalDate d = s.getJoinDate();
            if (d != null && d.isAfter(now.minusWeeks(4))) {
                int diff = (int) java.time.temporal.ChronoUnit.WEEKS.between(d, now);
                if (diff >= 0 && diff < 4) {
                    weeklyStudents[3 - diff]++;
                }
            }
        });

        studentSeries.getData().add(new XYChart.Data<>("W1", weeklyStudents[0]));
        studentSeries.getData().add(new XYChart.Data<>("W2", weeklyStudents[1]));
        studentSeries.getData().add(new XYChart.Data<>("W3", weeklyStudents[2]));
        studentSeries.getData().add(new XYChart.Data<>("W4", weeklyStudents[3]));
        studentChart.getData().add(studentSeries);
    }

    @FXML
    public void handleNewStudent() {
        switchView("/fxml/students.fxml");
    }

    @FXML
    public void handleRecordPayment() {
        switchView("/fxml/payments.fxml");
    }

    @FXML
    public void handleExportReport() {
        javafx.stage.FileChooser fileChooser = new javafx.stage.FileChooser();
        fileChooser.setTitle("Save Report");
        fileChooser.getExtensionFilters().add(new javafx.stage.FileChooser.ExtensionFilter("CSV Files", "*.csv"));
        fileChooser.setInitialFileName("academy_report.csv");
        
        java.io.File file = fileChooser.showSaveDialog(revenueChart.getScene().getWindow());
        
        if (file != null) {
            try (java.io.PrintWriter writer = new java.io.PrintWriter(file)) {
                writer.println("Academy Flow Summary Report");
                writer.println("Generated on," + LocalDate.now());
                writer.println();
                
                writer.println("Total Students," + studentService.getAllStudents().size());
                writer.println("Total Revenue," + financeService.getTotalRevenue());
                
                writer.println();
                writer.println("Student Details:");
                writer.println("ID,Name,Grade,Join Date");
                for (com.academyflow.models.Student s : studentService.getAllStudents()) {
                    writer.println(s.getId() + "," + s.getFullName() + "," + s.getGrade() + "," + s.getJoinDate());
                }
                
                javafx.scene.control.Alert alert = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.INFORMATION);
                alert.setTitle("Export Report");
                alert.setHeaderText(null);
                alert.setContentText("Report exported successfully to: " + file.getAbsolutePath());
                alert.showAndWait();
            } catch (Exception e) {
                e.printStackTrace();
                javafx.scene.control.Alert alert = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.ERROR);
                alert.setTitle("Export Error");
                alert.setHeaderText(null);
                alert.setContentText("Failed to export report: " + e.getMessage());
                alert.showAndWait();
            }
        }
    }

    private void switchView(String fxmlPath) {
        try {
            javafx.scene.Parent root = javafx.fxml.FXMLLoader.load(getClass().getResource(fxmlPath));
            javafx.scene.layout.StackPane contentArea = (javafx.scene.layout.StackPane) studentChart.getScene().lookup("#contentArea");
            if (contentArea != null) {
                contentArea.getChildren().setAll(root);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
