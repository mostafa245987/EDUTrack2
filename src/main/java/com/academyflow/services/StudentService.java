package com.academyflow.services;

import com.academyflow.dao.StudentDAO;
import com.academyflow.models.Student;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.util.List;

public class StudentService {
    private final StudentDAO studentDAO;

    public StudentService() {
        this.studentDAO = new StudentDAO();
    }

    public ObservableList<Student> getAllStudents() {
        return FXCollections.observableArrayList(studentDAO.findAll());
    }

    public boolean addStudent(Student student) {
        return studentDAO.save(student);
    }

    public boolean updateStudent(Student student) {
        return studentDAO.update(student);
    }

    public boolean deleteStudent(int id) {
        return studentDAO.delete(id);
    }
}
