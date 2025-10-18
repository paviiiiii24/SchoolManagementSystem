package com.schoolmanagement.dao;

import com.schoolmanagement.db.DbConnection;
import com.schoolmanagement.exception.RecordNotFoundException;
import com.schoolmanagement.model.Student;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

    public void save(Student s) throws SQLException {
        String sql = "INSERT INTO students(name, age, department_id) VALUES(?,?,?)";
        try (Connection c = DbConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, s.getName());
            ps.setInt(2, s.getAge());
            if (s.getDepartmentId() == null) ps.setNull(3, Types.INTEGER); else ps.setInt(3, s.getDepartmentId());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) { if (rs.next()) s.setId(rs.getInt(1)); }
        }
    }

    public List<Student> getAll() throws SQLException {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT * FROM students";
        try (Connection c = DbConnection.getConnection(); Statement st = c.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) list.add(new Student(rs.getInt("id"), rs.getString("name"), rs.getInt("age"), (Integer) rs.getObject("department_id")));
        }
        return list;
    }

    public Student getById(int id) throws SQLException, RecordNotFoundException {
        String sql = "SELECT * FROM students WHERE id=?";
        try (Connection c = DbConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return new Student(rs.getInt("id"), rs.getString("name"), rs.getInt("age"), (Integer) rs.getObject("department_id"));
                else throw new RecordNotFoundException("Student with id " + id + " not found.");
            }
        }
    }

    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM students WHERE id=?";
        try (Connection c = DbConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }
}
