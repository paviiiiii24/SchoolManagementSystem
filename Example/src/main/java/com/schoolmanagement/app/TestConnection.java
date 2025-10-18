package com.schoolmanagement.app;

import com.schoolmanagement.db.DbConnection;
import java.sql.Connection;

public class TestConnection {
    public static void main(String[] args) {
        try {
            Connection conn = DbConnection.getConnection();
            if (conn != null) {
                System.out.println("Connection successful!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
