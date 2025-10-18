package com.schoolmanagement.ui.forms;

import com.schoolmanagement.dao.FeeDAO;
import com.schoolmanagement.model.Fee;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Date;
import java.util.List;

public class FeeForm extends JFrame {
    private final FeeDAO dao = new FeeDAO();
    private final DefaultTableModel model = new DefaultTableModel(new String[]{"StudentID","Amount","Status","DueDate"},0);

    public FeeForm() {
        setTitle("Fees");
        setSize(750,480);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel top = new JPanel(new GridLayout(2,4,8,8));
        JTextField txtSid = new JTextField();
        JTextField txtAmt = new JTextField();
        JTextField txtDue = new JTextField();
        JButton btnAdd = new JButton("Add");
        JButton btnView = new JButton("View by Student");

        top.add(new JLabel("Student ID:")); top.add(txtSid);
        top.add(new JLabel("Amount:")); top.add(txtAmt);
        top.add(new JLabel("Due(yyyy-mm-dd):")); top.add(txtDue);
        top.add(btnAdd); top.add(btnView);
        add(top, BorderLayout.NORTH);

        JTable table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        btnAdd.addActionListener(a -> {
            try {
                int sid = Integer.parseInt(txtSid.getText().trim());
                double amt = Double.parseDouble(txtAmt.getText().trim());
                Date due = Date.valueOf(txtDue.getText().trim());
                dao.add(new Fee(sid, amt, "Pending", due));
                JOptionPane.showMessageDialog(this, "Fee added.");
            } catch (Exception ex) { JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage()); }
        });

        btnView.addActionListener(a -> {
            try {
                int sid = Integer.parseInt(txtSid.getText().trim());
                model.setRowCount(0);
                List<Fee> list = dao.getByStudent(sid);
                for (Fee f : list) model.addRow(new Object[]{f.studentId, f.getAmount(), f.getStatus(), f.getDueDate()});
            } catch (Exception ex) { JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage()); }
        });
    }
}
