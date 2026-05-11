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
        String sql = "INSERT INTO groups_table (name, teacher_id, room_id, schedule, price) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, group.getName());
            if (group.getTeacherId() > 0) pstmt.setInt(2, group.getTeacherId()); else pstmt.setNull(2, Types.INTEGER);
            if (group.getRoomId() > 0) pstmt.setInt(3, group.getRoomId()); else pstmt.setNull(3, Types.INTEGER);
            pstmt.setString(4, group.getSchedule());
            pstmt.setDouble(5, group.getPrice());
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean update(Group group) {
        String sql = "UPDATE groups_table SET name = ?, teacher_id = ?, room_id = ?, schedule = ?, price = ? WHERE id = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, group.getName());
            if (group.getTeacherId() > 0) pstmt.setInt(2, group.getTeacherId()); else pstmt.setNull(2, Types.INTEGER);
            if (group.getRoomId() > 0) pstmt.setInt(3, group.getRoomId()); else pstmt.setNull(3, Types.INTEGER);
            pstmt.setString(4, group.getSchedule());
            pstmt.setDouble(5, group.getPrice());
            pstmt.setInt(6, group.getId());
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

    private Group mapResultSetToGroup(ResultSet rs) throws SQLException {
        return new Group(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getInt("teacher_id"),
                rs.getInt("room_id"),
                rs.getString("schedule"),
                rs.getDouble("price")
        );
    }
}
