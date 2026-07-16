package org.example.service;

import java.util.ArrayList;

import  org.example.dao.StudentDAO;
import  org.example.entity.Student;

public class StudentService {

    StudentDAO dao = new StudentDAO();

    public int addStudent(Student s) {
        return dao.addStudent(s);
    }

    public ArrayList<Student> getAllStudents() {
        return dao.getAllStudents();
    }

    public Student searchStudent(int id) {
        return dao.searchStudent(id);
    }

    public int updateStudent(Student s) {
        return dao.updateStudent(s);
    }

    public int deleteStudent(int id) {
        return dao.deleteStudent(id);
    }
}