package com.schoolmanagement.ui;

import com.schoolmanagement.dao.AttendanceDAO;
import com.schoolmanagement.dao.FeeDAO;
import com.schoolmanagement.dao.StudentDAO;
import com.schoolmanagement.model.Fee;
import com.schoolmanagement.model.Student;

import javax.swing.*;
import java.sql.Date;
import java.util.List;

public class StudentDashboard extends JFrame {
    private final int studentId;

    public StudentDashboard(int studentId) {
        this.studentId = studentId;
        setTitle("Student Dashboard");
        setSize(600,400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel p = new JPanel(new java.awt.GridLayout(4,1,10,10));
        p.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));
        JButton btnProfile = new JButton("View My Profile");
        btnProfile.addActionListener(a -> showProfile());
        JButton btnAttendance = new JButton("View My Attendance");
        btnAttendance.addActionListener(a -> showAttendance());
        JButton btnFees = new JButton("View My Fees");
        btnFees.addActionListener(a -> showFees());
        JButton btnLogout = new JButton("Logout");
        btnLogout.addActionListener(a -> { dispose(); new LoginFrame().setVisible(true); });

        p.add(btnProfile); p.add(btnAttendance); p.add(btnFees); p.add(btnLogout);
        add(p);
    }

    private void showProfile() {
        try {
            StudentDAO sd = new StudentDAO();
            Student s = sd.getById(studentId);
            JOptionPane.showMessageDialog(this, s.toString(), "My Profile", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception e) { JOptionPane.showMessageDialog(this, "Error: " + e.getMessage()); }
    }

    private void showAttendance() {
        try {
            AttendanceDAO ad = new AttendanceDAO();
            List list = ad.getByStudent(studentId);
            JOptionPane.showMessageDialog(this, list.isEmpty() ? "No attendance records." : list.toString(), "Attendance", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception e) { JOptionPane.showMessageDialog(this, "Error: " + e.getMessage()); }
    }

    private void showFees() {
        try {
            FeeDAO fd = new FeeDAO();
            List<Fee> fees = fd.getByStudent(studentId);
            JOptionPane.showMessageDialog(this, fees.isEmpty() ? "No fee records." : fees.toString(), "Fees", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception e) { JOptionPane.showMessageDialog(this, "Error: " + e.getMessage()); }
    }
}
