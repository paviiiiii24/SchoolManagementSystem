package com.schoolmanagement.ui.forms;

import com.schoolmanagement.dao.MarksDAO;
import com.schoolmanagement.model.Mark;

import javax.swing.*;
import java.awt.*;

public class MarksForm extends JFrame {
    public MarksForm() {
        setTitle("Enter Marks");
        setSize(520,320);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(5,2,8,8));
        JTextField txtSid = new JTextField();
        JTextField txtCourse = new JTextField();
        JTextField txtExam = new JTextField();
        JTextField txtScore = new JTextField();
        JButton btnSave = new JButton("Save");

        add(new JLabel("Student ID:")); add(txtSid);
        add(new JLabel("Course ID:")); add(txtCourse);
        add(new JLabel("Exam:")); add(txtExam);
        add(new JLabel("Score:")); add(txtScore);
        add(new JPanel()); add(btnSave);

        btnSave.addActionListener(a -> {
            try {
                int sid = Integer.parseInt(txtSid.getText().trim());
                int cid = Integer.parseInt(txtCourse.getText().trim());
                String exam = txtExam.getText().trim();
                int score = Integer.parseInt(txtScore.getText().trim());
                MarksDAO mdao = new MarksDAO();
                mdao.save(new Mark(sid, cid, exam, score));
                JOptionPane.showMessageDialog(this, "Mark saved.");
            } catch (Exception ex) { JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage()); }
        });
    }
}
