package com.academyflow.dao;

import com.academyflow.models.Group;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class GroupDAO extends BaseDAO<Group> {

    @Override
    public Optional<Group> findById(int id) {
        String sql = "SELECT * FROM groups_table WHERE id = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return Optional.of(mapResultSetToGroup(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return Optional.empty();
    }

    @Override
    public List<Group> findAll() {
        List<Group> groups = new ArrayList<>();
        String sql = "SELECT * FROM groups_table";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                groups.add(mapResultSetToGroup(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return groups;
    }

    @Override
    public boolean save(Group group) {
        String sql = "INSERT INTO groups_table (name, teacher_id, schedule, price) VALUES (?, ?, ?, ?)";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, group.getName());
            if (group.getTeacherId() > 0) pstmt.setInt(2, group.getTeacherId()); else pstmt.setNull(2, Types.INTEGER);
            pstmt.setString(3, group.getSchedule());
            pstmt.setDouble(4, group.getPrice());
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean update(Group group) {
        String sql = "UPDATE groups_table SET name = ?, teacher_id = ?, schedule = ?, price = ? WHERE id = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, group.getName());
            if (group.getTeacherId() > 0) pstmt.setInt(2, group.getTeacherId()); else pstmt.setNull(2, Types.INTEGER);
            pstmt.setString(3, group.getSchedule());
            pstmt.setDouble(4, group.getPrice());
            pstmt.setInt(5, group.getId());
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean delete(int id) {
        String sql = "DELETE FROM groups_table WHERE id = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<com.academyflow.models.Student> getStudentsInGroup(int groupId) {
        List<com.academyflow.models.Student> students = new ArrayList<>();
        String sql = "SELECT s.* FROM students s " +
                     "JOIN student_groups sg ON s.id = sg.student_id " +
                     "WHERE sg.group_id = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, groupId);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                students.add(new com.academyflow.models.Student(
                        rs.getInt("id"),
                        rs.getString("full_name"),
                        rs.getString("parent_phone"),
                        rs.getString("grade"),
                        java.time.LocalDate.parse(rs.getString("join_date"))
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return students;
    }

    public boolean addStudentToGroup(int studentId, int groupId) {
        String sql = "INSERT OR IGNORE INTO student_groups (student_id, group_id) VALUES (?, ?)";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, studentId);
            pstmt.setInt(2, groupId);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean removeStudentFromGroup(int studentId, int groupId) {
        String sql = "DELETE FROM student_groups WHERE student_id = ? AND group_id = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, studentId);
            pstmt.setInt(2, groupId);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    private Group mapResultSetToGroup(ResultSet rs) throws SQLException {
        return new Group(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getInt("teacher_id"),
                rs.getString("schedule"),
                rs.getDouble("price")
        );
    }
}
