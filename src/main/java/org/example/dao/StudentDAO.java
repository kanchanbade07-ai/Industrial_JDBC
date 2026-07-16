package org.example.dao;

import java.sql.*;
import java.util.ArrayList;

import org.example.connection.DBConnection;
import org.example.entity.Student;

public class StudentDAO {

    Connection con = DBConnection.getConnection();

    // Insert
    public int addStudent(Student s) {

        try {

            PreparedStatement ps = con.prepareStatement(
                    "insert into student values(?,?,?,?,?)");

            ps.setInt(1, s.getId());
            ps.setString(2, s.getName());
            ps.setInt(3, s.getAge());
            ps.setString(4, s.getCourse());
            ps.setDouble(5, s.getMarks());

            return ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return 0;
    }

    // Display
    public ArrayList<Student> getAllStudents() {

        ArrayList<Student> list = new ArrayList<>();

        try {

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("select * from student");

            while (rs.next()) {

                Student s = new Student();

                s.setId(rs.getInt(1));
                s.setName(rs.getString(2));
                s.setAge(rs.getInt(3));
                s.setCourse(rs.getString(4));
                s.setMarks(rs.getDouble(5));

                list.add(s);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // Search
    public Student searchStudent(int id) {

        Student s = null;

        try {

            PreparedStatement ps = con.prepareStatement(
                    "select * from student where id=?");

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                s = new Student();

                s.setId(rs.getInt(1));
                s.setName(rs.getString(2));
                s.setAge(rs.getInt(3));
                s.setCourse(rs.getString(4));
                s.setMarks(rs.getDouble(5));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return s;
    }

    // Update
    public int updateStudent(Student s) {

        try {

            PreparedStatement ps = con.prepareStatement(
                    "update student set name=?,age=?,course=?,marks=? where id=?");

            ps.setString(1, s.getName());
            ps.setInt(2, s.getAge());
            ps.setString(3, s.getCourse());
            ps.setDouble(4, s.getMarks());
            ps.setInt(5, s.getId());

            return ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return 0;
    }

    // Delete
    public int deleteStudent(int id) {

        try {

            PreparedStatement ps = con.prepareStatement(
                    "delete from student where id=?");

            ps.setInt(1, id);

            return ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return 0;
    }
}