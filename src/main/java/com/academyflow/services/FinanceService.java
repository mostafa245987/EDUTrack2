package com.academyflow.services;

import com.academyflow.dao.PaymentDAO;
import com.academyflow.models.Payment;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class FinanceService {
    private final PaymentDAO paymentDAO;

    public FinanceService() {
        this.paymentDAO = new PaymentDAO();
    }

    public ObservableList<Payment> getAllPayments() {
        return FXCollections.observableArrayList(paymentDAO.findAll());
    }

    public boolean addPayment(Payment payment) {
        return paymentDAO.save(payment);
    }

    public boolean deletePayment(int id) {
        return paymentDAO.delete(id);
    }

    public double getTotalRevenue() {
        return paymentDAO.findAll().stream()
                .filter(p -> p.getStatus().name().equals("PAID"))
                .mapToDouble(Payment::getAmount)
                .sum();
    }
}
