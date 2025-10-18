package com.schoolmanagement.dao;

import com.schoolmanagement.db.DbConnection;
import com.schoolmanagement.model.Course;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CourseDAO {
    public void save(Course c1) throws SQLException {
        String sql = "INSERT INTO courses(name, credits, department_id) VALUES(?,?,?)";
        try (Connection c = DbConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, c1.name);
            ps.setInt(2, c1.credits);
            if (c1.departmentId == null) ps.setNull(3, Types.INTEGER); else ps.setInt(3, c1.departmentId);
            ps.executeUpdate();
        }
    }

    public List<Course> getAll() throws SQLException {
        List<Course> list = new ArrayList<>();
        String sql = "SELECT * FROM courses";
        try (Connection c = DbConnection.getConnection(); Statement st = c.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) list.add(new Course(rs.getInt("id"), rs.getString("name"), rs.getInt("credits"), (Integer) rs.getObject("department_id")));
        }
        return list;
    }
}
