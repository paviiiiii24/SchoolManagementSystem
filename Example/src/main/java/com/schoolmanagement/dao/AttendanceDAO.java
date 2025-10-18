package com.schoolmanagement.dao;

import com.schoolmanagement.db.DbConnection;
import com.schoolmanagement.model.Attendance;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AttendanceDAO {

    public void mark(Attendance a) throws SQLException {
        String sql = "INSERT INTO attendance(student_id, date, status) VALUES(?,?,?)";
        try (Connection c = DbConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, a.getStudentId());
            ps.setDate(2, a.getDate());
            ps.setString(3, a.getStatus());
            ps.executeUpdate();
        }
    }

    public List<Attendance> getByStudent(int studentId) throws SQLException {
        List<Attendance> list = new ArrayList<>();
        String sql = "SELECT * FROM attendance WHERE student_id=?";
        try (Connection c = DbConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, studentId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(new Attendance(rs.getInt("student_id"), rs.getDate("date"), rs.getString("status")));
            }
        }
        return list;
    }
}
