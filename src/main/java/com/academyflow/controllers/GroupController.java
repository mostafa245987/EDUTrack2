package com.academyflow.controllers;

import com.academyflow.models.Group;
import com.academyflow.models.Student;
import com.academyflow.services.GroupService;
import com.academyflow.services.StudentService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.util.StringConverter;
import org.kordamp.ikonli.javafx.FontIcon;

import java.util.Optional;

public class GroupController {
    @FXML private TableView<Group> groupTable;
    @FXML private TableColumn<Group, String> nameColumn;
    @FXML private TableColumn<Group, String> scheduleColumn;
    @FXML private TableColumn<Group, Number> priceColumn;
    @FXML private TableColumn<Group, Void> actionColumn;

    @FXML private TextField nameField;
    @FXML private ComboBox<String> day1ComboBox;
    @FXML private ComboBox<String> day2ComboBox;
    @FXML private TextField timeField;
    @FXML private TextField priceField;
    @FXML private TextField searchField;

    // Student Management Fields
    @FXML private TableView<Student> studentTable;
    @FXML private TableColumn<Student, String> studentNameColumn;
    @FXML private TableColumn<Student, String> studentGradeColumn;
    @FXML private TableColumn<Student, Void> studentActionColumn;
    @FXML private ComboBox<Student> studentComboBox;

    private final GroupService groupService = new GroupService();
    private final StudentService studentService = new StudentService();
    private ObservableList<Group> allGroups;
    private FilteredList<Group> filteredData;

    @FXML
    public void initialize() {
        nameColumn.setCellValueFactory(cellData -> cellData.getValue().nameProperty());
        scheduleColumn.setCellValueFactory(cellData -> cellData.getValue().scheduleProperty());
        priceColumn.setCellValueFactory(cellData -> cellData.getValue().priceProperty());
        setupGroupActionColumn();

        allGroups = groupService.getAllGroups();
        setupStudentTable();
        setupSearch();
        loadAllStudents();

        ObservableList<String> days = FXCollections.observableArrayList(
            "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"
        );
        day1ComboBox.setItems(days);
        day2ComboBox.setItems(days);

        groupTable.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                loadStudentsForGroup(newSelection.getId());
            } else {
                studentTable.getItems().clear();
            }
        });
    }

    private void setupGroupActionColumn() {
        actionColumn.setCellFactory(param -> new TableCell<>() {
            private final Button deleteBtn = new Button();
            {
                deleteBtn.getStyleClass().add("login-button");
                deleteBtn.setStyle("-fx-background-color: #ef4444; -fx-padding: 4 8;");
                FontIcon trashIcon = new FontIcon("fas-trash");
                trashIcon.setIconColor(Color.WHITE);
                trashIcon.setIconSize(10);
                deleteBtn.setGraphic(trashIcon);
                deleteBtn.setOnAction(event -> {
                    Group group = getTableView().getItems().get(getIndex());
                    handleDeleteGroup(group);
                });
                setAlignment(Pos.CENTER);
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    setGraphic(deleteBtn);
                }
            }
        });
    }

    private void setupStudentTable() {
        studentNameColumn.setCellValueFactory(cellData -> cellData.getValue().fullNameProperty());
        studentGradeColumn.setCellValueFactory(cellData -> cellData.getValue().gradeProperty());
        
        studentActionColumn.setCellFactory(param -> new TableCell<>() {
            private final Button deleteBtn = new Button();
            private final Button switchBtn = new Button();
            private final HBox container = new HBox(8);
            {
                deleteBtn.getStyleClass().add("login-button");
                deleteBtn.setStyle("-fx-background-color: #ef4444; -fx-padding: 4 8;");
                FontIcon trashIcon = new FontIcon("fas-trash");
                trashIcon.setIconColor(Color.WHITE);
                trashIcon.setIconSize(10);
                deleteBtn.setGraphic(trashIcon);
                deleteBtn.setOnAction(event -> {
                    Student student = getTableView().getItems().get(getIndex());
                    handleRemoveStudent(student);
                });

                switchBtn.getStyleClass().add("login-button");
                switchBtn.setStyle("-fx-background-color: #3b82f6; -fx-padding: 4 8;");
                FontIcon switchIcon = new FontIcon("fas-exchange-alt");
                switchIcon.setIconColor(Color.WHITE);
                switchIcon.setIconSize(10);
                switchBtn.setGraphic(switchIcon);
                switchBtn.setOnAction(event -> {
                    Student student = getTableView().getItems().get(getIndex());
                    handleSwitchStudent(student);
                });
                
                container.getChildren().addAll(switchBtn, deleteBtn);
                container.setAlignment(Pos.CENTER);
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    setGraphic(container);
                }
            }
        });

        studentComboBox.setConverter(new StringConverter<>() {
            @Override
            public String toString(Student student) {
                return student == null ? "" : student.getFullName();
            }
            @Override
            public Student fromString(String string) {
                return null;
            }
        });
    }

    private void loadAllStudents() {
        studentComboBox.setItems(studentService.getAllStudents());
    }

    private void loadStudentsForGroup(int groupId) {
        studentTable.setItems(groupService.getStudentsInGroup(groupId));
    }

    @FXML
    public void handleAddStudent() {
        Group selectedGroup = groupTable.getSelectionModel().getSelectedItem();
        Student selectedStudent = studentComboBox.getSelectionModel().getSelectedItem();

        if (selectedGroup != null && selectedStudent != null) {
            if (groupService.addStudentToGroup(selectedStudent.getId(), selectedGroup.getId())) {
                loadStudentsForGroup(selectedGroup.getId());
                studentComboBox.getSelectionModel().clearSelection();
            } else {
                showAlert("Error", "Failed to add student to group.", Alert.AlertType.ERROR);
            }
        } else {
            showAlert("Selection Required", "Please select both a group and a student.", Alert.AlertType.WARNING);
        }
    }

    private void handleRemoveStudent(Student student) {
        Group selectedGroup = groupTable.getSelectionModel().getSelectedItem();
        if (selectedGroup != null) {
            if (groupService.removeStudentFromGroup(student.getId(), selectedGroup.getId())) {
                loadStudentsForGroup(selectedGroup.getId());
            } else {
                showAlert("Error", "Failed to remove student from group.", Alert.AlertType.ERROR);
            }
        }
    }

    private void handleSwitchStudent(Student student) {
        Group currentGroup = groupTable.getSelectionModel().getSelectedItem();
        if (currentGroup == null) return;

        ObservableList<Group> otherGroups = groupService.getAllGroups().filtered(g -> g.getId() != currentGroup.getId());
        
        ChoiceDialog<Group> dialog = new ChoiceDialog<>(null, otherGroups);
        dialog.setTitle("Switch Group");
        dialog.setHeaderText("Switch " + student.getFullName() + " to another group");
        dialog.setContentText("Select Target Group:");
        
        // Custom converter for the dialog ChoiceBox
        dialog.getDialogPane().lookup(".choice-box"); // Ensure it exists
        
        Optional<Group> result = dialog.showAndWait();
        result.ifPresent(targetGroup -> {
            if (groupService.removeStudentFromGroup(student.getId(), currentGroup.getId())) {
                if (groupService.addStudentToGroup(student.getId(), targetGroup.getId())) {
                    loadStudentsForGroup(currentGroup.getId());
                } else {
                    // Rollback or show error
                    showAlert("Error", "Failed to add student to new group.", Alert.AlertType.ERROR);
                }
            } else {
                showAlert("Error", "Failed to remove student from current group.", Alert.AlertType.ERROR);
            }
        });
    }

    private void setupSearch() {
        filteredData = new FilteredList<>(allGroups, p -> true);

        searchField.textProperty().addListener((observable, oldValue, newValue) -> {
            filteredData.setPredicate(group -> {
                if (newValue == null || newValue.isEmpty()) {
                    return true;
                }
                String lowerCaseFilter = newValue.toLowerCase();
                if (group.getName() != null && group.getName().toLowerCase().contains(lowerCaseFilter)) {
                    return true;
                } else if (group.getSchedule() != null && group.getSchedule().toLowerCase().contains(lowerCaseFilter)) {
                    return true;
                }
                return false;
            });
        });

        SortedList<Group> sortedData = new SortedList<>(filteredData);
        sortedData.comparatorProperty().bind(groupTable.comparatorProperty());
        groupTable.setItems(sortedData);
    }

    @FXML
    public void handleCreate() {
        try {
            String name = nameField.getText();
            String day1 = day1ComboBox.getValue();
            String day2 = day2ComboBox.getValue();
            String time = timeField.getText();
            
            if (name == null || name.trim().isEmpty() || day1 == null || day2 == null || time == null || time.trim().isEmpty()) {
                showAlert("Validation Error", "Please fill in all fields (name, two days, and a time).", Alert.AlertType.WARNING);
                return;
            }
            if (day1.equals(day2)) {
                showAlert("Validation Error", "Please select two different days.", Alert.AlertType.WARNING);
                return;
            }
            
            // Check for time conflict across groups
            boolean timeConflict = groupService.getAllGroups().stream().anyMatch(g -> {
                String existingSchedule = g.getSchedule();
                if (existingSchedule == null) return false;
                boolean sameTime = existingSchedule.endsWith(time.trim());
                boolean sameDay = existingSchedule.contains(day1) || existingSchedule.contains(day2);
                return sameTime && sameDay;
            });
            
            if (timeConflict) {
                showAlert("Validation Error", "This time is already assigned to another group. Please pick a different time.", Alert.AlertType.WARNING);
                return;
            }

            String schedule = day1 + ", " + day2 + " " + time.trim();
            double price = Double.parseDouble(priceField.getText());

            Group group = new Group(0, name, 0, schedule, price);
            if (groupService.addGroup(group)) {
                allGroups.setAll(groupService.getAllGroups());
                clearFields();
            } else {
                showAlert("Database Error", "Failed to create group.", Alert.AlertType.ERROR);
            }
        } catch (NumberFormatException e) {
            showAlert("Invalid Input", "Please enter a valid price.", Alert.AlertType.ERROR);
        }
    }

    public void handleDeleteGroup(Group selected) {
        if (selected != null) {
            groupService.deleteGroup(selected.getId());
            allGroups.setAll(groupService.getAllGroups());
        }
    }

    private void clearFields() {
        nameField.clear();
        day1ComboBox.getSelectionModel().clearSelection();
        day2ComboBox.getSelectionModel().clearSelection();
        timeField.clear();
        priceField.clear();
    }

    private void showAlert(String title, String content, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}
