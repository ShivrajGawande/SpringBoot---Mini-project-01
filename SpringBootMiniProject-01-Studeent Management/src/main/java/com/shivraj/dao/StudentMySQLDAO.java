package com.shivraj.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.shivraj.model.Student;

@Repository
public class StudentMySQLDAO implements IStudentDAO {

    @Autowired
    private DataSource ds;

    // Queries with schema prefix
    private final String GET_ALLSTUD_QUERY = 
        "SELECT ID, NAME, SUBJECT, MARKS FROM student.student_info";
    private final String GET_ALLSTUD_MARKS_QUERY = 
        "SELECT AVG(MARKS) as average FROM student.student_info";
    private final String INSERT_STUDENT_QUERY = 
        "INSERT INTO student.student_info (NAME, SUBJECT, MARKS) VALUES (?, ?, ?)";
    private final String GET_STUD_BY_MARK_SUB = 
        "SELECT NAME, SUBJECT, MARKS FROM student.student_info WHERE NAME LIKE ?";
    private final String DELETE_BY_NAME_SUBJECT = 
        "DELETE FROM student.student_info WHERE NAME LIKE ? AND SUBJECT LIKE ?";
    private final String UPDATE_MARKS_BY_NAME_SUBJECT = 
        "UPDATE student.student_info SET MARKS = ? WHERE NAME LIKE ? AND SUBJECT LIKE ?";

    @Override
    public List<Student> getAllStudents() throws Exception {
        List<Student> students = new ArrayList<>();
        try (Connection con = ds.getConnection();
             PreparedStatement ps = con.prepareStatement(GET_ALLSTUD_QUERY);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Student s = new Student();
                s.setId(rs.getInt("ID"));
                s.setName(rs.getString("NAME"));
                s.setSubject(rs.getString("SUBJECT"));
                s.setMarks(rs.getDouble("MARKS"));
                students.add(s);
            }
        }
        return students;
    }

    @Override
    public List<Double> getAverage() throws Exception {
        List<Double> averages = new ArrayList<>();
        try (Connection con = ds.getConnection();
             PreparedStatement ps = con.prepareStatement(GET_ALLSTUD_MARKS_QUERY);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                averages.add(rs.getDouble("average"));
            }
        }
        return averages;
    }

    @Override
    public int addStudent(Student student) throws Exception {
        try (Connection con = ds.getConnection();
             PreparedStatement ps = con.prepareStatement(INSERT_STUDENT_QUERY)) {

            ps.setString(1, student.getName().toUpperCase());
            ps.setString(2, student.getSubject().toUpperCase());
            ps.setDouble(3, student.getMarks());

            return ps.executeUpdate();
        }
    }

    @Override
    public List<Student> getStudentMarkandSub(String studName) throws Exception {
        List<Student> students = new ArrayList<>();
        try (Connection con = ds.getConnection();
             PreparedStatement ps = con.prepareStatement(GET_STUD_BY_MARK_SUB)) {

            ps.setString(1, studName);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Student s = new Student();
                    s.setName(rs.getString("NAME"));
                    s.setSubject(rs.getString("SUBJECT"));
                    s.setMarks(rs.getDouble("MARKS"));
                    students.add(s);
                }
            }
        }
        return students;
    }

    @Override
    public int deleteStudentByNameAndSubject(String name, String subject) throws Exception {
        try (Connection con = ds.getConnection();
             PreparedStatement ps = con.prepareStatement(DELETE_BY_NAME_SUBJECT)) {

            ps.setString(1, name);
            ps.setString(2, subject);

            return ps.executeUpdate();
        }
    }

    @Override
    public int updateMarksByNameAndSubject(double marks, String name, String subject) throws Exception {
        try (Connection con = ds.getConnection();
             PreparedStatement ps = con.prepareStatement(UPDATE_MARKS_BY_NAME_SUBJECT)) {

            ps.setDouble(1, marks);
            ps.setString(2, name);
            ps.setString(3, subject);

            return ps.executeUpdate();
        }
    }
}
