package com.schoolmanagement.dao;

import com.schoolmanagement.db.DbConnection;
import com.schoolmanagement.exception.RecordNotFoundException;
import com.schoolmanagement.model.Staff;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StaffDAO {

    public void save(Staff s) throws SQLException {
        String sql = "INSERT INTO staff(name, department_id, course_id, role) VALUES(?,?,?,?)";
        try (Connection c = DbConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, s.getName());
            if (s.getDepartmentId() == null) ps.setNull(2, Types.INTEGER); else ps.setInt(2, s.getDepartmentId());
            if (s.getCourseId() == null) ps.setNull(3, Types.INTEGER); else ps.setInt(3, s.getCourseId());
            ps.setString(4, s.getRole());
            ps.executeUpdate();
        }
    }

    public List<Staff> getAll() throws SQLException {
        List<Staff> list = new ArrayList<>();
        String sql = "SELECT * FROM staff";
        try (Connection c = DbConnection.getConnection(); Statement st = c.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) list.add(new Staff(rs.getInt("id"), rs.getString("name"), (Integer) rs.getObject("department_id"), (Integer) rs.getObject("course_id"), rs.getString("role")));
        }
        return list;
    }

    public Staff getById(int id) throws SQLException, RecordNotFoundException {
        String sql = "SELECT * FROM staff WHERE id=?";
        try (Connection c = DbConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return new Staff(rs.getInt("id"), rs.getString("name"), (Integer) rs.getObject("department_id"), (Integer) rs.getObject("course_id"), rs.getString("role"));
                else throw new RecordNotFoundException("Staff with id " + id + " not found.");
            }
        }
    }

    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM staff WHERE id=?";
        try (Connection c = DbConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }
}
