package com.academyflow.models;

import javafx.beans.property.*;

public class Group {
    private final IntegerProperty id = new SimpleIntegerProperty();
    private final StringProperty name = new SimpleStringProperty();
    private final IntegerProperty teacherId = new SimpleIntegerProperty();
    private final IntegerProperty roomId = new SimpleIntegerProperty();
    private final StringProperty schedule = new SimpleStringProperty();
    private final DoubleProperty price = new SimpleDoubleProperty();

    public Group() {}

    public Group(int id, String name, int teacherId, int roomId, String schedule, double price) {
        this.id.set(id);
        this.name.set(name);
        this.teacherId.set(teacherId);
        this.roomId.set(roomId);
        this.schedule.set(schedule);
        this.price.set(price);
    }

    public int getId() { return id.get(); }
    public IntegerProperty idProperty() { return id; }
    public void setId(int id) { this.id.set(id); }

    public String getName() { return name.get(); }
    public StringProperty nameProperty() { return name; }
    public void setName(String name) { this.name.set(name); }

    public int getTeacherId() { return teacherId.get(); }
    public IntegerProperty teacherIdProperty() { return teacherId; }
    public void setTeacherId(int teacherId) { this.teacherId.set(teacherId); }

    public int getRoomId() { return roomId.get(); }
    public IntegerProperty roomIdProperty() { return roomId; }
    public void setRoomId(int roomId) { this.roomId.set(roomId); }

    public String getSchedule() { return schedule.get(); }
    public StringProperty scheduleProperty() { return schedule; }
    public void setSchedule(String schedule) { this.schedule.set(schedule); }

    public double getPrice() { return price.get(); }
    public DoubleProperty priceProperty() { return price; }
    public void setPrice(double price) { this.price.set(price); }
}
