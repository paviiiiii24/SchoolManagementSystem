package com.schoolmanagement.dao;

import com.schoolmanagement.db.DbConnection;
import com.schoolmanagement.model.User;
import com.schoolmanagement.util.PasswordUtils;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserDAO {

    public User login(String username, String password) throws Exception {
        String sql = "SELECT id, username, password_hash, role FROM users WHERE username=?";
        try (Connection c = DbConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    String hash = rs.getString("password_hash");
                    if (PasswordUtils.verify(password, hash)) {
                        return new User(rs.getInt("id"), rs.getString("username"), rs.getString("role"));
                    }
                }
            }
        }
        return null;
    }

    // helper to register initial users easily
    public void register(String username, String plainPassword, String role) throws Exception {
        String sql = "INSERT INTO users(username, password_hash, role) VALUES(?,?,?)";
        try (Connection c = DbConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, PasswordUtils.hash(plainPassword));
            ps.setString(3, role);
            ps.executeUpdate();
        }
    }
}
