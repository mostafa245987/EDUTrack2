package com.academyflow.controllers;

import com.academyflow.dao.AttendanceDAO;
import com.academyflow.enums.AttendanceStatus;
import com.academyflow.models.Attendance;
import com.academyflow.models.AttendanceRow;
import com.academyflow.models.Group;
import com.academyflow.models.Student;
import com.academyflow.services.GroupService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.ComboBoxTableCell;
import javafx.util.StringConverter;
import java.time.LocalDate;
import java.util.List;

public class AttendanceController {
    @FXML private ComboBox<Group> groupComboBox;
    @FXML private DatePicker datePicker;
    @FXML private TableView<AttendanceRow> attendanceTable;
    @FXML private TableColumn<AttendanceRow, String> studentNameColumn;
    @FXML private TableColumn<AttendanceRow, AttendanceStatus> statusColumn;

    private final GroupService groupService = new GroupService();
    private final AttendanceDAO attendanceDAO = new AttendanceDAO();
    private final ObservableList<AttendanceRow> attendanceRows = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        datePicker.setValue(LocalDate.now());

        groupComboBox.setItems(groupService.getAllGroups());
        groupComboBox.setConverter(new StringConverter<>() {
            @Override
            public String toString(Group group) {
                return group == null ? "" : group.getName();
            }
            @Override
            public Group fromString(String string) {
                return null;
            }
        });

        studentNameColumn.setCellValueFactory(cellData -> cellData.getValue().studentNameProperty());

        statusColumn.setCellValueFactory(cellData -> cellData.getValue().statusProperty());
        statusColumn.setCellFactory(ComboBoxTableCell.forTableColumn(AttendanceStatus.values()));
        
        attendanceTable.setItems(attendanceRows);
        attendanceTable.setEditable(true);

        groupComboBox.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                // Update DatePicker to only allow selected days
                String schedule = newVal.getSchedule();
                if (schedule != null && schedule.contains(", ")) {
                    String[] parts = schedule.split(" ");
                    if (parts.length >= 2) {
                        String day1 = parts[0].replace(",", "").trim().toUpperCase();
                        String day2 = parts[1].trim().toUpperCase();
                        
                        javafx.util.Callback<DatePicker, DateCell> dayCellFactory = new javafx.util.Callback<>() {
                            @Override
                            public DateCell call(final DatePicker dp) {
                                return new DateCell() {
                                    @Override
                                    public void updateItem(LocalDate item, boolean empty) {
                                        super.updateItem(item, empty);
                                        if (item != null && !empty) {
                                            String itemDay = item.getDayOfWeek().name();
                                            if (!itemDay.equals(day1) && !itemDay.equals(day2)) {
                                                setDisable(true);
                                                setStyle("-fx-background-color: #334155;"); // visual cue for disabled
                                            }
                                        }
                                    }
                                };
                            }
                        };
                        datePicker.setDayCellFactory(dayCellFactory);
                        
                        // Clear current date if it's invalid
                        if (datePicker.getValue() != null) {
                            String currentDay = datePicker.getValue().getDayOfWeek().name();
                            if (!currentDay.equals(day1) && !currentDay.equals(day2)) {
                                datePicker.setValue(null);
                                attendanceRows.clear();
                                return; // don't load attendance
                            }
                        }
                    }
                }
                
                if (datePicker.getValue() != null) {
                    handleLoadAttendance();
                }
            }
        });
    }

    @FXML
    public void handleLoadAttendance() {
        Group selectedGroup = groupComboBox.getValue();
        LocalDate selectedDate = datePicker.getValue();

        if (selectedGroup == null || selectedDate == null) {
            return;
        }

        attendanceRows.clear();
        
        // Fetch students in this group
        ObservableList<Student> students = groupService.getStudentsInGroup(selectedGroup.getId());
        
        // Check existing attendance for this group and date
        List<Attendance> existingRecords = attendanceDAO.findAll().stream()
            .filter(a -> a.getGroupId() == selectedGroup.getId() && a.getDate().equals(selectedDate))
            .toList();

        for (Student student : students) {
            AttendanceRow row = new AttendanceRow(student);
            
            // If there's an existing record, set the status to it
            existingRecords.stream()
                .filter(a -> a.getStudentId() == student.getId())
                .findFirst()
                .ifPresent(a -> row.setStatus(a.getStatus()));
                
            attendanceRows.add(row);
        }
    }

    @FXML
    public void handleSaveAttendance() {
        Group selectedGroup = groupComboBox.getValue();
        LocalDate selectedDate = datePicker.getValue();

        if (selectedGroup == null || selectedDate == null) {
            showAlert("Error", "Please select a group and a date.", Alert.AlertType.WARNING);
            return;
        }

        // To keep it simple, we delete existing records for this group and date and re-insert them
        List<Attendance> existingRecords = attendanceDAO.findAll().stream()
            .filter(a -> a.getGroupId() == selectedGroup.getId() && a.getDate().equals(selectedDate))
            .toList();
            
        for (Attendance a : existingRecords) {
            attendanceDAO.delete(a.getId());
        }

        int savedCount = 0;
        for (AttendanceRow row : attendanceRows) {
            Attendance newRecord = new Attendance(0, row.getStudent().getId(), selectedGroup.getId(), selectedDate, row.getStatus());
            if (attendanceDAO.save(newRecord)) {
                savedCount++;
            }
        }

        if (savedCount > 0) {
            showAlert("Success", "Attendance saved successfully!", Alert.AlertType.INFORMATION);
        } else if (attendanceRows.isEmpty()) {
            showAlert("Info", "No students in this group to save attendance for.", Alert.AlertType.INFORMATION);
        } else {
            showAlert("Error", "Failed to save attendance.", Alert.AlertType.ERROR);
        }
    }

    private void showAlert(String title, String content, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}
