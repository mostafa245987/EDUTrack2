package com.academyflow.models;

import javafx.beans.property.*;
import java.time.LocalDate;

public class Student {
    private final IntegerProperty id = new SimpleIntegerProperty();
    private final StringProperty fullName = new SimpleStringProperty();
    private final StringProperty parentPhone = new SimpleStringProperty();
    private final StringProperty grade = new SimpleStringProperty();
    private final ObjectProperty<LocalDate> joinDate = new SimpleObjectProperty<>();

    public Student() {}

    public Student(int id, String fullName, String parentPhone, String grade, LocalDate joinDate) {
        this.id.set(id);
        this.fullName.set(fullName);
        this.parentPhone.set(parentPhone);
        this.grade.set(grade);
        this.joinDate.set(joinDate);
    }

    public int getId() { return id.get(); }
    public IntegerProperty idProperty() { return id; }
    public void setId(int id) { this.id.set(id); }

    public String getFullName() { return fullName.get(); }
    public StringProperty fullNameProperty() { return fullName; }
    public void setFullName(String fullName) { this.fullName.set(fullName); }

    public String getParentPhone() { return parentPhone.get(); }
    public StringProperty parentPhoneProperty() { return parentPhone; }
    public void setParentPhone(String parentPhone) { this.parentPhone.set(parentPhone); }

    public String getGrade() { return grade.get(); }
    public StringProperty gradeProperty() { return grade; }
    public void setGrade(String grade) { this.grade.set(grade); }

    public LocalDate getJoinDate() { return joinDate.get(); }
    public ObjectProperty<LocalDate> joinDateProperty() { return joinDate; }
    public void setJoinDate(LocalDate joinDate) { this.joinDate.set(joinDate); }
}
