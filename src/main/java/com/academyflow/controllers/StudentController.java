package com.academyflow.controllers;

import com.academyflow.models.Student;
import com.academyflow.services.StudentService;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import java.time.LocalDate;

public class StudentController {
    @FXML private TableView<Student> studentTable;
    @FXML private TableColumn<Student, Integer> idColumn;
    @FXML private TableColumn<Student, String> nameColumn;
    @FXML private TableColumn<Student, String> phoneColumn;
    @FXML private TableColumn<Student, String> gradeColumn;
    @FXML private TableColumn<Student, String> joinDateColumn;

    @FXML private TextField nameField;
    @FXML private TextField phoneField;
    @FXML private TextField gradeField;
    @FXML private TextField searchField;

    private final StudentService studentService = new StudentService();

    @FXML
    public void initialize() {
        idColumn.setCellValueFactory(cellData -> cellData.getValue().idProperty().asObject());
        nameColumn.setCellValueFactory(cellData -> cellData.getValue().fullNameProperty());
        phoneColumn.setCellValueFactory(cellData -> cellData.getValue().parentPhoneProperty());
        gradeColumn.setCellValueFactory(cellData -> cellData.getValue().gradeProperty());
        joinDateColumn.setCellValueFactory(cellData -> cellData.getValue().joinDateProperty().asString());

        setupSearch();
    }

    private void setupSearch() {
        FilteredList<Student> filteredData = new FilteredList<>(studentService.getAllStudents(), p -> true);

        searchField.textProperty().addListener((observable, oldValue, newValue) -> {
            filteredData.setPredicate(student -> {
                if (newValue == null || newValue.isEmpty()) {
                    return true;
                }
                String lowerCaseFilter = newValue.toLowerCase();
                if (student.getFullName().toLowerCase().contains(lowerCaseFilter)) {
                    return true;
                } else if (student.getParentPhone().toLowerCase().contains(lowerCaseFilter)) {
                    return true;
                }
                return false;
            });
        });

        SortedList<Student> sortedData = new SortedList<>(filteredData);
        sortedData.comparatorProperty().bind(studentTable.comparatorProperty());
        studentTable.setItems(sortedData);
    }

    private void refreshTable() {
        setupSearch(); // Re-initialize search with fresh data
    }

    @FXML
    public void handleAdd() {
        if (!validateInput()) return;

        Student student = new Student(0, nameField.getText(), phoneField.getText(), gradeField.getText(), LocalDate.now());
        if (studentService.addStudent(student)) {
            refreshTable();
            clearFields();
        }
    }

    @FXML
    public void handleDelete() {
        Student selected = studentTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Delete Student");
            alert.setHeaderText("Are you sure you want to delete " + selected.getFullName() + "?");
            alert.showAndWait().ifPresent(response -> {
                if (response == ButtonType.OK) {
                    studentService.deleteStudent(selected.getId());
                    refreshTable();
                }
            });
        }
    }

    private boolean validateInput() {
        if (nameField.getText().isEmpty() || phoneField.getText().isEmpty() || gradeField.getText().isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Validation Error");
            alert.setHeaderText("All fields are required");
            alert.showAndWait();
            return false;
        }
        return true;
    }

    private void clearFields() {
        nameField.clear();
        phoneField.clear();
        gradeField.clear();
    }
}
