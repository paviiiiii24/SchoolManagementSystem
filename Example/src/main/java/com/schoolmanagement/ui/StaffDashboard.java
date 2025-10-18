package com.schoolmanagement.ui;

import com.schoolmanagement.ui.forms.AttendanceForm;
import com.schoolmanagement.ui.forms.MarksForm;
import com.schoolmanagement.ui.forms.StudentForm;

import javax.swing.*;
import java.awt.*;

public class StaffDashboard extends JFrame {
    public StaffDashboard() {
        setTitle("Staff Dashboard");
        setSize(600,400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel p = new JPanel(new GridLayout(2,2,12,12));
        p.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));
        JButton btnView = new JButton("View Students");
        btnView.addActionListener(a -> new StudentForm().setVisible(true));
        JButton btnMark = new JButton("Mark Attendance");
        btnMark.addActionListener(a -> new AttendanceForm().setVisible(true));
        JButton btnMarks = new JButton("Enter Marks");
        btnMarks.addActionListener(a -> new MarksForm().setVisible(true));
        JButton btnLogout = new JButton("Logout");
        btnLogout.addActionListener(a -> { dispose(); new LoginFrame().setVisible(true); });

        p.add(btnView); p.add(btnMark); p.add(btnMarks); p.add(btnLogout);
        add(p);
    }
}
