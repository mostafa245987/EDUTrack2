package com.academyflow.models;

import com.academyflow.enums.AttendanceStatus;
import javafx.beans.property.*;
import java.time.LocalDate;

public class Attendance {
    private final IntegerProperty id = new SimpleIntegerProperty();
    private final IntegerProperty studentId = new SimpleIntegerProperty();
    private final IntegerProperty groupId = new SimpleIntegerProperty();
    private final ObjectProperty<LocalDate> date = new SimpleObjectProperty<>();
    private final ObjectProperty<AttendanceStatus> status = new SimpleObjectProperty<>();

    public Attendance() {}

    public Attendance(int id, int studentId, int groupId, LocalDate date, AttendanceStatus status) {
        this.id.set(id);
        this.studentId.set(studentId);
        this.groupId.set(groupId);
        this.date.set(date);
        this.status.set(status);
    }

    public int getId() { return id.get(); }
    public IntegerProperty idProperty() { return id; }
    public void setId(int id) { this.id.set(id); }

    public int getStudentId() { return studentId.get(); }
    public IntegerProperty studentIdProperty() { return studentId; }
    public void setStudentId(int studentId) { this.studentId.set(studentId); }

    public int getGroupId() { return groupId.get(); }
    public IntegerProperty groupIdProperty() { return groupId; }
    public void setGroupId(int groupId) { this.groupId.set(groupId); }

    public LocalDate getDate() { return date.get(); }
    public ObjectProperty<LocalDate> dateProperty() { return date; }
    public void setDate(LocalDate date) { this.date.set(date); }

    public AttendanceStatus getStatus() { return status.get(); }
    public ObjectProperty<AttendanceStatus> statusProperty() { return status; }
    public void setStatus(AttendanceStatus status) { this.status.set(status); }
}
