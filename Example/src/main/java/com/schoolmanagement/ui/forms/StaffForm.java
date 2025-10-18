package com.schoolmanagement.ui.forms;

import com.schoolmanagement.dao.StaffDAO;
import com.schoolmanagement.model.Staff;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class StaffForm extends JFrame {
    private final StaffDAO dao = new StaffDAO();
    private final DefaultTableModel model = new DefaultTableModel(new String[]{"ID","Name","DeptID","CourseID","Role"},0);

    public StaffForm() {
        setTitle("Manage Staff");
        setSize(800,480);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel top = new JPanel(new GridLayout(2,5,8,8));
        JTextField txtName = new JTextField();
        JTextField txtDept = new JTextField();
        JTextField txtCourse = new JTextField();
        JTextField txtRole = new JTextField();
        JButton btnAdd = new JButton("Add");
        JButton btnRefresh = new JButton("Refresh");

        top.add(new JLabel("Name:")); top.add(txtName);
        top.add(new JLabel("Dept ID:")); top.add(txtDept);
        top.add(new JLabel("Course ID:")); top.add(txtCourse);
        top.add(new JLabel("Role:")); top.add(txtRole);
        top.add(btnAdd); top.add(btnRefresh);

        add(top, BorderLayout.NORTH);
        JTable table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JTextField txtDelId = new JTextField(10);
        JButton btnDel = new JButton("Delete by ID");
        bottom.add(new JLabel("ID:")); bottom.add(txtDelId); bottom.add(btnDel);
        add(bottom, BorderLayout.SOUTH);

        btnAdd.addActionListener(a -> {
            try {
                String name = txtName.getText().trim();
                Integer dept = txtDept.getText().trim().isEmpty() ? null : Integer.parseInt(txtDept.getText().trim());
                Integer course = txtCourse.getText().trim().isEmpty() ? null : Integer.parseInt(txtCourse.getText().trim());
                String role = txtRole.getText().trim();
                dao.save(new Staff(name, dept, course, role));
                JOptionPane.showMessageDialog(this,"Staff added.");
                refresh();
            } catch (Exception ex) { JOptionPane.showMessageDialog(this,"Error: "+ex.getMessage()); }
        });
        btnRefresh.addActionListener(a -> refresh());
        btnDel.addActionListener(a -> {
            try {
                int id = Integer.parseInt(txtDelId.getText().trim());
                boolean ok = dao.delete(id);
                JOptionPane.showMessageDialog(this, ok ? "Deleted." : "Not found.");
                refresh();
            } catch (Exception ex) { JOptionPane.showMessageDialog(this,"Error: "+ex.getMessage()); }
        });

        refresh();
    }

    private void refresh() {
        try {
            model.setRowCount(0);
            List<Staff> list = dao.getAll();
            for (Staff s : list) model.addRow(new Object[]{s.getId(), s.getName(), s.getDepartmentId(), s.getCourseId(), s.getRole()});
        } catch (Exception e) { JOptionPane.showMessageDialog(this,"Error: "+e.getMessage()); }
    }
}
