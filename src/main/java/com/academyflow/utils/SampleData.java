package com.academyflow.utils;

import com.academyflow.dao.StudentDAO;
import com.academyflow.models.Student;
import java.time.LocalDate;

public class SampleData {
    public static void initialize() {
        StudentDAO studentDAO = new StudentDAO();
        if (studentDAO.findAll().isEmpty()) {
            studentDAO.save(new Student(0, "John Doe", "0123456789", "Grade 10", LocalDate.now()));
            studentDAO.save(new Student(0, "Jane Smith", "0987654321", "Grade 11", LocalDate.now()));
            studentDAO.save(new Student(0, "Omar Ali", "0111223344", "Grade 12", LocalDate.now()));
            studentDAO.save(new Student(0, "Sara Connor", "0222333444", "Grade 10", LocalDate.now()));
            studentDAO.save(new Student(0, "Michael Chen", "0333444555", "Grade 11", LocalDate.now()));
            studentDAO.save(new Student(0, "Emily White", "0444555666", "Grade 9", LocalDate.now()));
            studentDAO.save(new Student(0, "David Kim", "0555666777", "Grade 12", LocalDate.now()));
            studentDAO.save(new Student(0, "Sophia Martinez", "0666777888", "Grade 10", LocalDate.now()));
            studentDAO.save(new Student(0, "James Wilson", "0777888999", "Grade 11", LocalDate.now()));
            studentDAO.save(new Student(0, "Olivia Taylor", "0888999000", "Grade 9", LocalDate.now()));
            System.out.println("Sample student data initialized.");
        }
    }
}
