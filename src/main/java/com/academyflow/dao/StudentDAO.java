package com.academyflow.dao;

import com.academyflow.models.Student;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class StudentDAO extends BaseDAO<Student> {

    @Override
    public Optional<Student> findById(int id) {
        String sql = "SELECT * FROM students WHERE id = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return Optional.of(mapResultSetToStudent(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return Optional.empty();
    }

    @Override
    public List<Student> findAll() {
        List<Student> students = new ArrayList<>();
        String sql = "SELECT * FROM students";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                students.add(mapResultSetToStudent(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return students;
    }

    private int getNextAvailableId() {
        try {
            String checkOne = "SELECT id FROM students WHERE id = 1";
            try (ResultSet rs1 = connection.createStatement().executeQuery(checkOne)) {
                if (!rs1.next()) {
                    return 1;
                }
            }
            String sql = "SELECT MIN(t1.id + 1) AS next_id FROM students t1 LEFT JOIN students t2 ON t1.id + 1 = t2.id WHERE t2.id IS NULL";
            try (Statement stmt = connection.createStatement();
                 ResultSet rs = stmt.executeQuery(sql)) {
                if (rs.next()) {
                    int nextId = rs.getInt("next_id");
                    if (nextId > 0) return nextId;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }

    @Override
    public boolean save(Student student) {
        int nextId = getNextAvailableId();
        String sql;
        if (nextId > 0) {
            sql = "INSERT INTO students (id, full_name, parent_phone, grade, join_date) VALUES (?, ?, ?, ?, ?)";
        } else {
            sql = "INSERT INTO students (full_name, parent_phone, grade, join_date) VALUES (?, ?, ?, ?)";
        }
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            int paramIdx = 1;
            if (nextId > 0) {
                pstmt.setInt(paramIdx++, nextId);
            }
            pstmt.setString(paramIdx++, student.getFullName());
            pstmt.setString(paramIdx++, student.getParentPhone());
            pstmt.setString(paramIdx++, student.getGrade());
            pstmt.setString(paramIdx++, student.getJoinDate().toString());
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean update(Student student) {
        String sql = "UPDATE students SET full_name = ?, parent_phone = ?, grade = ?, join_date = ? WHERE id = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, student.getFullName());
            pstmt.setString(2, student.getParentPhone());
            pstmt.setString(3, student.getGrade());
            pstmt.setString(4, student.getJoinDate().toString());
            pstmt.setInt(5, student.getId());
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean delete(int id) {
        String sql = "DELETE FROM students WHERE id = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    private Student mapResultSetToStudent(ResultSet rs) throws SQLException {
        return new Student(
                rs.getInt("id"),
                rs.getString("full_name"),
                rs.getString("parent_phone"),
                rs.getString("grade"),
                LocalDate.parse(rs.getString("join_date"))
        );
    }
}
