package com.academyflow.controllers;

import com.academyflow.models.Student;
import com.academyflow.services.StudentService;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import java.time.LocalDate;

public class StudentController {
    @FXML private TableView<Student> studentTable;
    @FXML private TableColumn<Student, String> nameColumn;
    @FXML private TableColumn<Student, String> phoneColumn;
    @FXML private TableColumn<Student, String> gradeColumn;

    @FXML private TextField nameField;
    @FXML private TextField phoneField;
    @FXML private TextField gradeField;

    private final StudentService studentService = new StudentService();

    @FXML
    public void initialize() {
        nameColumn.setCellValueFactory(cellData -> cellData.getValue().fullNameProperty());
        phoneColumn.setCellValueFactory(cellData -> cellData.getValue().parentPhoneProperty());
        gradeColumn.setCellValueFactory(cellData -> cellData.getValue().gradeProperty());

        refreshTable();
    }

    private void refreshTable() {
        studentTable.setItems(studentService.getAllStudents());
    }

    @FXML
    public void handleAdd() {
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
            studentService.deleteStudent(selected.getId());
            refreshTable();
        }
    }

    private void clearFields() {
        nameField.clear();
        phoneField.clear();
        gradeField.clear();
    }
}
