package com.schoolmanagement.dao;

import com.schoolmanagement.db.DbConnection;
import com.schoolmanagement.exception.RecordNotFoundException;
import com.schoolmanagement.model.Fee;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FeeDAO {

    public void add(Fee f) throws SQLException {
        String sql = "INSERT INTO fees(student_id, amount, status, due_date) VALUES(?,?,?,?)";
        try (Connection c = DbConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, f.getStudentId());
            ps.setDouble(2, f.getAmount());
            ps.setString(3, f.getStatus());
            ps.setDate(4, f.getDueDate());
            ps.executeUpdate();
        }
    }

    public List<Fee> getByStudent(int studentId) throws SQLException {
        List<Fee> list = new ArrayList<>();
        String sql = "SELECT * FROM fees WHERE student_id=?";
        try (Connection c = DbConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, studentId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(new Fee(rs.getInt("student_id"), rs.getDouble("amount"), rs.getString("status"), rs.getDate("due_date")));
            }
        }
        return list;
    }

    public void pay(int feeId) throws SQLException, RecordNotFoundException {
        String sel = "SELECT id FROM fees WHERE id=?";
        try (Connection c = DbConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sel)) {
            ps.setInt(1, feeId);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) throw new RecordNotFoundException("Fee id " + feeId + " not found.");
            }
        }
        String upd = "UPDATE fees SET status='Paid' WHERE id=?";
        try (Connection c = DbConnection.getConnection(); PreparedStatement ps = c.prepareStatement(upd)) {
            ps.setInt(1, feeId);
            ps.executeUpdate();
        }
    }
}
