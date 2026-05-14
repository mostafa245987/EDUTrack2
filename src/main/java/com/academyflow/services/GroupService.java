package com.academyflow.services;

import com.academyflow.dao.GroupDAO;
import com.academyflow.models.Group;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class GroupService {
    private final GroupDAO groupDAO;

    public GroupService() {
        this.groupDAO = new GroupDAO();
    }

    public ObservableList<Group> getAllGroups() {
        return FXCollections.observableArrayList(groupDAO.findAll());
    }

    public boolean addGroup(Group group) {
        return groupDAO.save(group);
    }

    public boolean updateGroup(Group group) {
        return groupDAO.update(group);
    }

    public boolean deleteGroup(int id) {
        return groupDAO.delete(id);
    }

    public ObservableList<com.academyflow.models.Student> getStudentsInGroup(int groupId) {
        return FXCollections.observableArrayList(groupDAO.getStudentsInGroup(groupId));
    }

    public boolean addStudentToGroup(int studentId, int groupId) {
        return groupDAO.addStudentToGroup(studentId, groupId);
    }

    public boolean removeStudentFromGroup(int studentId, int groupId) {
        return groupDAO.removeStudentFromGroup(studentId, groupId);
    }
}
