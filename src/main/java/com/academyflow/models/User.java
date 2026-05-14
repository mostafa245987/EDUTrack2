package com.academyflow.models;

import com.academyflow.enums.UserRole;
import javafx.beans.property.*;

public class User {
    private final IntegerProperty id = new SimpleIntegerProperty();
    private final StringProperty username = new SimpleStringProperty();
    private final StringProperty password = new SimpleStringProperty();
    private final ObjectProperty<UserRole> role = new SimpleObjectProperty<>();

    public User() {}

    public User(int id, String username, String password, UserRole role) {
        this.id.set(id);
        this.username.set(username);
        this.password.set(password);
        this.role.set(role);
    }

    public int getId() { return id.get(); }
    public IntegerProperty idProperty() { return id; }
    public void setId(int id) { this.id.set(id); }

    public String getUsername() { return username.get(); }
    public StringProperty usernameProperty() { return username; }
    public void setUsername(String username) { this.username.set(username); }

    public String getPassword() { return password.get(); }
    public StringProperty passwordProperty() { return password; }
    public void setPassword(String password) { this.password.set(password); }

    public UserRole getRole() { return role.get(); }
    public ObjectProperty<UserRole> roleProperty() { return role; }
    public void setRole(UserRole role) { this.role.set(role); }
}
