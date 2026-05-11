package com.academyflow.controllers;

import com.academyflow.enums.PaymentStatus;
import com.academyflow.enums.PaymentType;
import com.academyflow.models.Payment;
import com.academyflow.services.FinanceService;
import javafx.collections.FXCollections;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import java.time.LocalDate;

public class PaymentController {
    @FXML private TableView<Payment> paymentTable;
    @FXML private TableColumn<Payment, Number> studentIdColumn;
    @FXML private TableColumn<Payment, Number> amountColumn;
    @FXML private TableColumn<Payment, String> typeColumn;
    @FXML private TableColumn<Payment, String> dueDateColumn;
    @FXML private TableColumn<Payment, String> statusColumn;

    @FXML private TextField studentIdField;
    @FXML private TextField amountField;
    @FXML private ComboBox<PaymentType> typeComboBox;
    @FXML private ComboBox<PaymentStatus> statusComboBox;
    @FXML private TextField searchField;

    private final FinanceService financeService = new FinanceService();

    @FXML
    public void initialize() {
        studentIdColumn.setCellValueFactory(cellData -> cellData.getValue().studentIdProperty());
        amountColumn.setCellValueFactory(cellData -> cellData.getValue().amountProperty());
        typeColumn.setCellValueFactory(cellData -> cellData.getValue().paymentTypeProperty().asString());
        dueDateColumn.setCellValueFactory(cellData -> cellData.getValue().dueDateProperty().asString());
        statusColumn.setCellValueFactory(cellData -> cellData.getValue().statusProperty().asString());

        typeComboBox.setItems(FXCollections.observableArrayList(PaymentType.values()));
        statusComboBox.setItems(FXCollections.observableArrayList(PaymentStatus.values()));

        setupSearch();
    }

    private void setupSearch() {
        FilteredList<Payment> filteredData = new FilteredList<>(financeService.getAllPayments(), p -> true);

        searchField.textProperty().addListener((observable, oldValue, newValue) -> {
            filteredData.setPredicate(payment -> {
                if (newValue == null || newValue.isEmpty()) {
                    return true;
                }
                String lowerCaseFilter = newValue.toLowerCase();
                if (String.valueOf(payment.getStudentId()).contains(lowerCaseFilter)) {
                    return true;
                } else if (payment.getStatus().name().toLowerCase().contains(lowerCaseFilter)) {
                    return true;
                }
                return false;
            });
        });

        SortedList<Payment> sortedData = new SortedList<>(filteredData);
        sortedData.comparatorProperty().bind(paymentTable.comparatorProperty());
        paymentTable.setItems(sortedData);
    }

    @FXML
    public void handleRecord() {
        try {
            int studentId = Integer.parseInt(studentIdField.getText());
            double amount = Double.parseDouble(amountField.getText());
            PaymentType type = typeComboBox.getValue();
            PaymentStatus status = statusComboBox.getValue();

            if (type == null || status == null) {
                showAlert("Missing Selection", "Please select payment type and status.", Alert.AlertType.WARNING);
                return;
            }

            Payment payment = new Payment(0, studentId, amount, type, LocalDate.now().plusDays(7), status);
            if (financeService.addPayment(payment)) {
                setupSearch();
                clearFields();
            }
        } catch (NumberFormatException e) {
            showAlert("Invalid Input", "Please enter valid numeric values for ID and Amount.", Alert.AlertType.ERROR);
        }
    }

    private void clearFields() {
        studentIdField.clear();
        amountField.clear();
        typeComboBox.getSelectionModel().clearSelection();
        statusComboBox.getSelectionModel().clearSelection();
    }

    private void showAlert(String title, String content, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}
