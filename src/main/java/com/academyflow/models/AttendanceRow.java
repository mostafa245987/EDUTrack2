package com.academyflow.models;

import com.academyflow.enums.AttendanceStatus;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import java.time.LocalDate;

public class AttendanceRow {
    private final Student student;
    private final ObjectProperty<AttendanceStatus> status = new SimpleObjectProperty<>(AttendanceStatus.PRESENT);

    public AttendanceRow(Student student) {
        this.student = student;
    }

    public Student getStudent() {
        return student;
    }

    public String getStudentName() {
        return student.getFullName();
    }

    public StringProperty studentNameProperty() {
        return new SimpleStringProperty(student.getFullName());
    }

    public AttendanceStatus getStatus() {
        return status.get();
    }

    public void setStatus(AttendanceStatus status) {
        this.status.set(status);
    }

    public ObjectProperty<AttendanceStatus> statusProperty() {
        return status;
    }
}
