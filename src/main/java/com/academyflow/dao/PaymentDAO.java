package com.academyflow.dao;

import com.academyflow.enums.PaymentStatus;
import com.academyflow.enums.PaymentType;
import com.academyflow.models.Payment;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class PaymentDAO extends BaseDAO<Payment> {

    @Override
    public Optional<Payment> findById(int id) {
        String sql = "SELECT p.*, g.name as group_name FROM payments p LEFT JOIN groups_table g ON p.group_id = g.id WHERE p.id = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return Optional.of(mapResultSetToPayment(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return Optional.empty();
    }

    @Override
    public List<Payment> findAll() {
        List<Payment> payments = new ArrayList<>();
        String sql = "SELECT p.*, g.name as group_name FROM payments p LEFT JOIN groups_table g ON p.group_id = g.id";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                payments.add(mapResultSetToPayment(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return payments;
    }

    @Override
    public boolean save(Payment payment) {
        String sql = "INSERT INTO payments (student_id, group_id, amount, payment_type, due_date, status) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, payment.getStudentId());
            pstmt.setInt(2, payment.getGroupId());
            pstmt.setDouble(3, payment.getAmount());
            pstmt.setString(4, payment.getPaymentType().name());
            pstmt.setString(5, payment.getDueDate().toString());
            pstmt.setString(6, payment.getStatus().name());
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean update(Payment payment) {
        String sql = "UPDATE payments SET student_id = ?, group_id = ?, amount = ?, payment_type = ?, due_date = ?, status = ? WHERE id = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, payment.getStudentId());
            pstmt.setInt(2, payment.getGroupId());
            pstmt.setDouble(3, payment.getAmount());
            pstmt.setString(4, payment.getPaymentType().name());
            pstmt.setString(5, payment.getDueDate().toString());
            pstmt.setString(6, payment.getStatus().name());
            pstmt.setInt(7, payment.getId());
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean delete(int id) {
        String sql = "DELETE FROM payments WHERE id = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    private Payment mapResultSetToPayment(ResultSet rs) throws SQLException {
        return new Payment(
                rs.getInt("id"),
                rs.getInt("student_id"),
                rs.getInt("group_id"),
                rs.getString("group_name"),
                rs.getDouble("amount"),
                PaymentType.valueOf(rs.getString("payment_type")),
                LocalDate.parse(rs.getString("due_date")),
                PaymentStatus.valueOf(rs.getString("status"))
        );
    }
}
