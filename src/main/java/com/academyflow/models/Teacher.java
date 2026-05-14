package com.academyflow.models;

import javafx.beans.property.*;

public class Teacher {
    private final IntegerProperty id = new SimpleIntegerProperty();
    private final StringProperty fullName = new SimpleStringProperty();
    private final StringProperty subject = new SimpleStringProperty();
    private final StringProperty phone = new SimpleStringProperty();

    public Teacher() {}

    public Teacher(int id, String fullName, String subject, String phone) {
        this.id.set(id);
        this.fullName.set(fullName);
        this.subject.set(subject);
        this.phone.set(phone);
    }

    public int getId() { return id.get(); }
    public IntegerProperty idProperty() { return id; }
    public void setId(int id) { this.id.set(id); }

    public String getFullName() { return fullName.get(); }
    public StringProperty fullNameProperty() { return fullName; }
    public void setFullName(String fullName) { this.fullName.set(fullName); }

    public String getSubject() { return subject.get(); }
    public StringProperty subjectProperty() { return subject; }
    public void setSubject(String subject) { this.subject.set(subject); }

    public String getPhone() { return phone.get(); }
    public StringProperty phoneProperty() { return phone; }
    public void setPhone(String phone) { this.phone.set(phone); }
}
