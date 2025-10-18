package com.schoolmanagement.ui.forms;

import com.schoolmanagement.dao.StudentDAO;
import com.schoolmanagement.model.Student;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class StudentForm extends JFrame {
    private final StudentDAO dao = new StudentDAO();
    private final DefaultTableModel tblModel = new DefaultTableModel(new String[]{"ID","Name","Age","DeptID"}, 0);

    public StudentForm() {
        setTitle("Manage Students");
        setSize(750,480);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel top = new JPanel(new GridLayout(2,4,8,8));
        JTextField txtName = new JTextField();
        JTextField txtAge = new JTextField();
        JTextField txtDept = new JTextField();
        JButton btnAdd = new JButton("Add");
        JButton btnRefresh = new JButton("Refresh");
        JButton btnDelete = new JButton("Delete by ID");
        JTextField txtDelId = new JTextField();

        top.add(new JLabel("Name:")); top.add(txtName);
        top.add(new JLabel("Age:")); top.add(txtAge);
        top.add(new JLabel("Dept ID:")); top.add(txtDept);
        top.add(btnAdd); top.add(btnRefresh);

        add(top, BorderLayout.NORTH);

        JTable table = new JTable(tblModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel bottom = new JPanel(new GridLayout(1,2,8,8));
        bottom.add(txtDelId); bottom.add(btnDelete);
        add(bottom, BorderLayout.SOUTH);

        btnAdd.addActionListener(a -> {
            try {
                String name = txtName.getText().trim();
                int age = Integer.parseInt(txtAge.getText().trim());
                String deptStr = txtDept.getText().trim();
                Integer dept = deptStr.isEmpty() ? null : Integer.parseInt(deptStr);
                dao.save(new Student(name, age, dept));
                JOptionPane.showMessageDialog(this,"Student added.");
                refresh();
            } catch (Exception ex) { JOptionPane.showMessageDialog(this,"Error: " + ex.getMessage()); }
        });

        btnRefresh.addActionListener(a -> refresh());

        btnDelete.addActionListener(a -> {
            try {
                int id = Integer.parseInt(txtDelId.getText().trim());
                boolean ok = dao.delete(id);
                JOptionPane.showMessageDialog(this, ok ? "Deleted." : "Not found.");
                refresh();
            } catch (Exception ex) { JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage()); }
        });

        refresh();
    }

    private void refresh() {
        try {
            tblModel.setRowCount(0);
            List<Student> list = dao.getAll();
            for (Student s : list) tblModel.addRow(new Object[]{s.getId(), s.getName(), s.getAge(), s.getDepartmentId()});
        } catch (Exception e) { JOptionPane.showMessageDialog(this, "Error: " + e.getMessage()); }
    }
}
