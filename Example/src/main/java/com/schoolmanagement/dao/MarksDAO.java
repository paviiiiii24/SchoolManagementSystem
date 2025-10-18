package com.schoolmanagement.dao;

import com.schoolmanagement.db.DbConnection;
import com.schoolmanagement.model.Mark;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class MarksDAO {
    public void save(Mark m) throws Exception {
        String sql = "INSERT INTO marks(student_id, course_id, exam, score) VALUES(?,?,?,?)";
        try (Connection c = DbConnection.getConnection(); 
             PreparedStatement ps = c.prepareStatement(sql)) {
            
            ps.setInt(1, m.getStudentId());
            ps.setInt(2, m.getCourseId());
            ps.setString(3, m.getExam());
            ps.setInt(4, m.getScore());
            
            ps.executeUpdate();
            
            
            
        }
    }
}
