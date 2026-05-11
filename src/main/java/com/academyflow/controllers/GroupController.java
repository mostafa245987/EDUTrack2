package com.academyflow.controllers;

import com.academyflow.models.Group;
import com.academyflow.services.GroupService;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class GroupController {
    @FXML private TableView<Group> groupTable;
    @FXML private TableColumn<Group, String> nameColumn;
    @FXML private TableColumn<Group, Number> teacherColumn;
    @FXML private TableColumn<Group, Number> roomColumn;
    @FXML private TableColumn<Group, String> scheduleColumn;
    @FXML private TableColumn<Group, Number> priceColumn;

    @FXML private TextField nameField;
    @FXML private TextField scheduleField;
    @FXML private TextField priceField;
    @FXML private TextField searchField;

    private final GroupService groupService = new GroupService();

    @FXML
    public void initialize() {
        nameColumn.setCellValueFactory(cellData -> cellData.getValue().nameProperty());
        teacherColumn.setCellValueFactory(cellData -> cellData.getValue().teacherIdProperty());
        roomColumn.setCellValueFactory(cellData -> cellData.getValue().roomIdProperty());
        scheduleColumn.setCellValueFactory(cellData -> cellData.getValue().scheduleProperty());
        priceColumn.setCellValueFactory(cellData -> cellData.getValue().priceProperty());

        setupSearch();
    }

    private void setupSearch() {
        FilteredList<Group> filteredData = new FilteredList<>(groupService.getAllGroups(), p -> true);

        searchField.textProperty().addListener((observable, oldValue, newValue) -> {
            filteredData.setPredicate(group -> {
                if (newValue == null || newValue.isEmpty()) {
                    return true;
                }
                String lowerCaseFilter = newValue.toLowerCase();
                if (group.getName().toLowerCase().contains(lowerCaseFilter)) {
                    return true;
                } else if (group.getSchedule().toLowerCase().contains(lowerCaseFilter)) {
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
            String schedule = scheduleField.getText();
            double price = Double.parseDouble(priceField.getText());

            // Default teacher and room for now
            Group group = new Group(0, name, 1, 1, schedule, price);
            if (groupService.addGroup(group)) {
                setupSearch();
                clearFields();
            }
        } catch (NumberFormatException e) {
            showAlert("Invalid Input", "Please enter a valid price.", Alert.AlertType.ERROR);
        }
    }

    @FXML
    public void handleDelete() {
        Group selected = groupTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            groupService.deleteGroup(selected.getId());
            setupSearch();
        }
    }

    private void clearFields() {
        nameField.clear();
        scheduleField.clear();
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
