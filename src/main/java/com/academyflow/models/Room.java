package com.academyflow.models;

import com.academyflow.enums.RoomType;
import javafx.beans.property.*;

public class Room {
    private final IntegerProperty id = new SimpleIntegerProperty();
    private final StringProperty roomCode = new SimpleStringProperty();
    private final StringProperty building = new SimpleStringProperty();
    private final IntegerProperty floor = new SimpleIntegerProperty();
    private final IntegerProperty capacity = new SimpleIntegerProperty();
    private final ObjectProperty<RoomType> type = new SimpleObjectProperty<>();

    public Room() {}

    public Room(int id, String roomCode, String building, int floor, int capacity, RoomType type) {
        this.id.set(id);
        this.roomCode.set(roomCode);
        this.building.set(building);
        this.floor.set(floor);
        this.capacity.set(capacity);
        this.type.set(type);
    }

    public int getId() { return id.get(); }
    public IntegerProperty idProperty() { return id; }
    public void setId(int id) { this.id.set(id); }

    public String getRoomCode() { return roomCode.get(); }
    public StringProperty roomCodeProperty() { return roomCode; }
    public void setRoomCode(String roomCode) { this.roomCode.set(roomCode); }

    public String getBuilding() { return building.get(); }
    public StringProperty buildingProperty() { return building; }
    public void setBuilding(String building) { this.building.set(building); }

    public int getFloor() { return floor.get(); }
    public IntegerProperty floorProperty() { return floor; }
    public void setFloor(int floor) { this.floor.set(floor); }

    public int getCapacity() { return capacity.get(); }
    public IntegerProperty capacityProperty() { return capacity; }
    public void setCapacity(int capacity) { this.capacity.set(capacity); }

    public RoomType getType() { return type.get(); }
    public ObjectProperty<RoomType> typeProperty() { return type; }
    public void setType(RoomType type) { this.type.set(type); }
}
