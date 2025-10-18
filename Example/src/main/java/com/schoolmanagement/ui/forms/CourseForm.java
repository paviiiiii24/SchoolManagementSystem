package com.schoolmanagement.ui.forms;

import com.schoolmanagement.dao.CourseDAO;
import com.schoolmanagement.model.Course;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class CourseForm extends JFrame {
    private final CourseDAO dao = new CourseDAO();
    private final DefaultTableModel model = new DefaultTableModel(new String[]{"ID","Name","Credits","DeptID"},0);

    public CourseForm() {
        setTitle("Manage Courses");
        setSize(700,480);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel top = new JPanel(new GridLayout(1,5,8,8));
        JTextField txtName = new JTextField();
        JTextField txtCredits = new JTextField();
        JTextField txtDept = new JTextField();
        JButton btnAdd = new JButton("Add");
        JButton btnRefresh = new JButton("Refresh");

        top.add(new JLabel("Name:")); top.add(txtName);
        top.add(new JLabel("Credits:")); top.add(txtCredits);
        top.add(new JLabel("Dept ID:")); top.add(txtDept);
        top.add(btnAdd); top.add(btnRefresh);
        add(top, BorderLayout.NORTH);

        JTable table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        btnAdd.addActionListener(a -> {
            try {
                String name = txtName.getText().trim();
                int credits = Integer.parseInt(txtCredits.getText().trim());
                Integer dept = txtDept.getText().trim().isEmpty() ? null : Integer.parseInt(txtDept.getText().trim());
                dao.save(new Course(name, credits, dept));
                JOptionPane.showMessageDialog(this, "Course added.");
                refresh();
            } catch (Exception ex) { JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage()); }
        });

        btnRefresh.addActionListener(a -> refresh());
        refresh();
    }

    private void refresh() {
        try {
            model.setRowCount(0);
            List<Course> list = dao.getAll();
            for (Course c : list) model.addRow(new Object[]{c.id, c.name, c.credits, c.departmentId});
        } catch (Exception e) { JOptionPane.showMessageDialog(this, "Error: " + e.getMessage()); }
    }
}
