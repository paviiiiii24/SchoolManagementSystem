package com.schoolmanagement.ui.forms;

import com.schoolmanagement.dao.AttendanceDAO;
import com.schoolmanagement.model.Attendance;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Date;
import java.util.List;

public class AttendanceForm extends JFrame {
    private final AttendanceDAO dao = new AttendanceDAO();
    private final DefaultTableModel model = new DefaultTableModel(new String[]{"StudentID","Date","Status"},0);

    public AttendanceForm() {
        setTitle("Attendance");
        setSize(600,420);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel top = new JPanel(new FlowLayout());
        JTextField txtSid = new JTextField(6);
        JTextField txtDate = new JTextField(10);
        JTextField txtStatus = new JTextField(8);
        JButton btnMark = new JButton("Mark");
        top.add(new JLabel("Student ID:")); top.add(txtSid);
        top.add(new JLabel("Date(yyyy-mm-dd):")); top.add(txtDate);
        top.add(new JLabel("Status:")); top.add(txtStatus);
        top.add(btnMark);
        add(top, BorderLayout.NORTH);

        JTable table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        btnMark.addActionListener(a -> {
            try {
                int sid = Integer.parseInt(txtSid.getText().trim());
                Date date = Date.valueOf(txtDate.getText().trim());
                String status = txtStatus.getText().trim();
                dao.mark(new Attendance(sid, date, status));
                JOptionPane.showMessageDialog(this, "Attendance marked.");
            } catch (Exception ex) { JOptionPane.showMessageDialog(this, "Error: "+ex.getMessage()); }
        });

        String sidStr = JOptionPane.showInputDialog(this, "Enter student id to view attendance (or blank):");
        try {
            model.setRowCount(0);
            if (sidStr != null && !sidStr.trim().isEmpty()) {
                List<Attendance> list = dao.getByStudent(Integer.parseInt(sidStr.trim()));
                for (Attendance a : list) model.addRow(new Object[]{a.getStudentId(), a.getDate(), a.getStatus()});
            }
        } catch (Exception ex) { /* ignore */ }
    }
}
