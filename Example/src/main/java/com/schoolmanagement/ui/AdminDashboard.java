package com.schoolmanagement.ui;

import com.schoolmanagement.ui.forms.*;

import javax.swing.*;
import java.awt.*;

public class AdminDashboard extends JFrame {
    public AdminDashboard() {
        setTitle("Admin Dashboard");
        setSize(800,520);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel p = new JPanel(new GridLayout(2,4,12,12));
        p.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        JButton btnStudents = new JButton("Manage Students");
        btnStudents.addActionListener(a -> new StudentForm().setVisible(true));
        JButton btnStaff = new JButton("Manage Staff");
        btnStaff.addActionListener(a -> new StaffForm().setVisible(true));
        JButton btnCourses = new JButton("Manage Courses");
        btnCourses.addActionListener(a -> new CourseForm().setVisible(true));
        JButton btnDepartments = new JButton("Manage Departments");
        btnDepartments.addActionListener(a -> JOptionPane.showMessageDialog(this, "Departments form can be added similarly"));
        JButton btnAttendance = new JButton("Attendance");
        btnAttendance.addActionListener(a -> new AttendanceForm().setVisible(true));
        JButton btnFees = new JButton("Fees");
        btnFees.addActionListener(a -> new FeeForm().setVisible(true));
        JButton btnMarks = new JButton("Marks");
        btnMarks.addActionListener(a -> new MarksForm().setVisible(true));
        JButton btnLogout = new JButton("Logout");
        btnLogout.addActionListener(a -> { dispose(); new LoginFrame().setVisible(true); });

        p.add(btnStudents); p.add(btnStaff); p.add(btnCourses); p.add(btnDepartments);
        p.add(btnAttendance); p.add(btnFees); p.add(btnMarks); p.add(btnLogout);

        add(p);
    }
}
