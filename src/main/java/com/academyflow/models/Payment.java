package com.academyflow.models;

import com.academyflow.enums.PaymentStatus;
import com.academyflow.enums.PaymentType;
import javafx.beans.property.*;
import java.time.LocalDate;

public class Payment {
    private final IntegerProperty id = new SimpleIntegerProperty();
    private final IntegerProperty studentId = new SimpleIntegerProperty();
    private final IntegerProperty groupId = new SimpleIntegerProperty();
    private final StringProperty groupName = new SimpleStringProperty();
    private final DoubleProperty amount = new SimpleDoubleProperty();
    private final ObjectProperty<PaymentType> paymentType = new SimpleObjectProperty<>();
    private final ObjectProperty<LocalDate> dueDate = new SimpleObjectProperty<>();
    private final ObjectProperty<PaymentStatus> status = new SimpleObjectProperty<>();

    public Payment() {}

    public Payment(int id, int studentId, int groupId, String groupName, double amount, PaymentType paymentType, LocalDate dueDate, PaymentStatus status) {
        this.id.set(id);
        this.studentId.set(studentId);
        this.groupId.set(groupId);
        this.groupName.set(groupName);
        this.amount.set(amount);
        this.paymentType.set(paymentType);
        this.dueDate.set(dueDate);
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

    public String getGroupName() { return groupName.get(); }
    public StringProperty groupNameProperty() { return groupName; }
    public void setGroupName(String groupName) { this.groupName.set(groupName); }

    public double getAmount() { return amount.get(); }
    public DoubleProperty amountProperty() { return amount; }
    public void setAmount(double amount) { this.amount.set(amount); }

    public PaymentType getPaymentType() { return paymentType.get(); }
    public ObjectProperty<PaymentType> paymentTypeProperty() { return paymentType; }
    public void setPaymentType(PaymentType paymentType) { this.paymentType.set(paymentType); }

    public LocalDate getDueDate() { return dueDate.get(); }
    public ObjectProperty<LocalDate> dueDateProperty() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate.set(dueDate); }

    public PaymentStatus getStatus() { return status.get(); }
    public ObjectProperty<PaymentStatus> statusProperty() { return status; }
    public void setStatus(PaymentStatus status) { this.status.set(status); }
}
