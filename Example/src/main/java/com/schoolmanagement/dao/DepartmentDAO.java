package com.schoolmanagement.dao;

import com.schoolmanagement.db.DbConnection;
import com.schoolmanagement.model.Department;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DepartmentDAO {
    public void save(Department d) throws SQLException {
        String sql = "INSERT INTO departments(name, head) VALUES(?,?)";
        try (Connection c = DbConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, d.name);
            ps.setString(2, d.head);
            ps.executeUpdate();
        }
    }

    public List<Department> getAll() throws SQLException {
        List<Department> list = new ArrayList<>();
        String sql = "SELECT * FROM departments";
        try (Connection c = DbConnection.getConnection(); Statement st = c.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) list.add(new Department(rs.getInt("id"), rs.getString("name"), rs.getString("head")));
        }
        return list;
    }
}
