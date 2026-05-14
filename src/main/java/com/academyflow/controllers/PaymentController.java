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
import com.academyflow.models.Group;
import com.academyflow.models.Student;
import com.academyflow.services.GroupService;
import javafx.util.StringConverter;

public class PaymentController {
    @FXML private TableView<Payment> paymentTable;
    @FXML private TableColumn<Payment, Number> studentIdColumn;
    @FXML private TableColumn<Payment, String> groupColumn;
    @FXML private TableColumn<Payment, Number> amountColumn;
    @FXML private TableColumn<Payment, String> typeColumn;
    @FXML private TableColumn<Payment, String> dueDateColumn;
    @FXML private TableColumn<Payment, String> statusColumn;

    @FXML private TableView<Payment> latePaymentTable;
    @FXML private TableColumn<Payment, Number> lateStudentIdColumn;
    @FXML private TableColumn<Payment, String> lateGroupColumn;
    @FXML private TableColumn<Payment, Number> lateAmountColumn;
    @FXML private TableColumn<Payment, String> lateTypeColumn;
    @FXML private TableColumn<Payment, String> lateDueDateColumn;
    @FXML private TableColumn<Payment, String> lateStatusColumn;

    @FXML private ComboBox<Group> groupComboBox;
    @FXML private ComboBox<Student> studentComboBox;
    @FXML private DatePicker paymentDatePicker;
    @FXML private TextField amountField;
    @FXML private ComboBox<PaymentType> typeComboBox;
    @FXML private ComboBox<PaymentStatus> statusComboBox;
    @FXML private TextField searchField;

    private final FinanceService financeService = new FinanceService();
    private final GroupService groupService = new GroupService();

    @FXML
    public void initialize() {
        setupTableColumns(paymentTable, studentIdColumn, groupColumn, amountColumn, typeColumn, dueDateColumn, statusColumn);
        setupTableColumns(latePaymentTable, lateStudentIdColumn, lateGroupColumn, lateAmountColumn, lateTypeColumn, lateDueDateColumn, lateStatusColumn);

        typeComboBox.setItems(FXCollections.observableArrayList(PaymentType.values()));
        statusComboBox.setItems(FXCollections.observableArrayList(PaymentStatus.values()));

        setupSelectionLogic();
        setupSearch();
    }

    private void setupTableColumns(TableView<Payment> table, TableColumn<Payment, Number> idCol, TableColumn<Payment, String> grpCol, TableColumn<Payment, Number> amtCol,
                                 TableColumn<Payment, String> typeCol, TableColumn<Payment, String> dateCol, TableColumn<Payment, String> statusCol) {
        idCol.setCellValueFactory(cellData -> cellData.getValue().studentIdProperty());
        grpCol.setCellValueFactory(cellData -> cellData.getValue().groupNameProperty());
        amtCol.setCellValueFactory(cellData -> cellData.getValue().amountProperty());
        typeCol.setCellValueFactory(cellData -> cellData.getValue().paymentTypeProperty().asString());
        dateCol.setCellValueFactory(cellData -> cellData.getValue().dueDateProperty().asString());
        statusCol.setCellValueFactory(cellData -> cellData.getValue().statusProperty().asString());
    }

    private void setupSelectionLogic() {
        groupComboBox.setItems(groupService.getAllGroups());
        groupComboBox.setConverter(new StringConverter<>() {
            @Override public String toString(Group group) { return group == null ? "" : group.getName(); }
            @Override public Group fromString(String string) { return null; }
        });

        groupComboBox.valueProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                studentComboBox.setItems(groupService.getStudentsInGroup(newVal.getId()));
                amountField.setText(String.valueOf(newVal.getPrice()));
            } else {
                studentComboBox.setItems(FXCollections.observableArrayList());
                amountField.clear();
            }
        });

        studentComboBox.setConverter(new StringConverter<>() {
            @Override public String toString(Student student) { return student == null ? "" : student.getFullName(); }
            @Override public Student fromString(String string) { return null; }
        });
    }

    private void setupSearch() {
        FilteredList<Payment> allPayments = new FilteredList<>(financeService.getAllPayments(), p -> true);
        
        searchField.textProperty().addListener((observable, oldValue, newValue) -> {
            allPayments.setPredicate(payment -> {
                if (newValue == null || newValue.isEmpty()) return true;
                String lowerCaseFilter = newValue.toLowerCase();
                return String.valueOf(payment.getStudentId()).contains(lowerCaseFilter) || 
                       payment.getStatus().name().toLowerCase().contains(lowerCaseFilter);
            });
        });

        FilteredList<Payment> generalPayments = new FilteredList<>(allPayments, p -> p.getStatus() != PaymentStatus.LATE);
        FilteredList<Payment> latePayments = new FilteredList<>(allPayments, p -> p.getStatus() == PaymentStatus.LATE);

        SortedList<Payment> sortedGeneral = new SortedList<>(generalPayments);
        sortedGeneral.comparatorProperty().bind(paymentTable.comparatorProperty());
        paymentTable.setItems(sortedGeneral);

        SortedList<Payment> sortedLate = new SortedList<>(latePayments);
        sortedLate.comparatorProperty().bind(latePaymentTable.comparatorProperty());
        latePaymentTable.setItems(sortedLate);
    }

    @FXML
    public void handleRecord() {
        try {
            Group group = groupComboBox.getValue();
            Student student = studentComboBox.getValue();
            if (student == null || group == null) {
                showAlert("Missing Selection", "Please select both a group and a student.", Alert.AlertType.WARNING);
                return;
            }

            double amount = Double.parseDouble(amountField.getText());
            PaymentType type = typeComboBox.getValue();
            PaymentStatus status = statusComboBox.getValue();
            LocalDate date = paymentDatePicker.getValue();

            if (type == null || status == null || date == null) {
                showAlert("Missing Selection", "Please fill in all fields (amount, date, type, and status).", Alert.AlertType.WARNING);
                return;
            }

            Payment payment = new Payment(0, student.getId(), group.getId(), group.getName(), amount, type, date, status);
            if (financeService.addPayment(payment)) {
                setupSearch();
                clearFields();
            }
        } catch (NumberFormatException e) {
            showAlert("Invalid Input", "Please enter a valid numeric value for Amount.", Alert.AlertType.ERROR);
        }
    }

    @FXML
    public void handleDelete() {
        Payment selectedGeneral = paymentTable.getSelectionModel().getSelectedItem();
        Payment selectedLate = latePaymentTable.getSelectionModel().getSelectedItem();

        Payment toDelete = selectedGeneral != null ? selectedGeneral : selectedLate;

        if (toDelete != null) {
            if (financeService.deletePayment(toDelete.getId())) {
                setupSearch();
            } else {
                showAlert("Error", "Failed to delete payment.", Alert.AlertType.ERROR);
            }
        } else {
            showAlert("Selection Required", "Please select a payment to delete.", Alert.AlertType.WARNING);
        }
    }

    private void clearFields() {
        groupComboBox.getSelectionModel().clearSelection();
        studentComboBox.getSelectionModel().clearSelection();
        amountField.clear();
        paymentDatePicker.setValue(null);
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
