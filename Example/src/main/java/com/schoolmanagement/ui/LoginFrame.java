package com.schoolmanagement.ui;

import com.schoolmanagement.dao.UserDAO;
import com.schoolmanagement.exception.InvalidLoginException;
import com.schoolmanagement.model.User;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class LoginFrame extends JFrame {
    private final JTextField txtUser = new JTextField(20);
    private final JPasswordField txtPass = new JPasswordField(20);

    public LoginFrame() {
        setTitle("School Management - Login");
        setSize(420,220);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel p = new JPanel(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(8,8,8,8);
        c.gridx = 0; c.gridy = 0; p.add(new JLabel("Username:"), c);
        c.gridx = 1; p.add(txtUser, c);
        c.gridx = 0; c.gridy = 1; p.add(new JLabel("Password:"), c);
        c.gridx = 1; p.add(txtPass, c);

        JButton btnLogin = new JButton("Login");
        btnLogin.addActionListener(this::onLogin);
        c.gridx = 0; c.gridy = 2; c.gridwidth = 2;
        p.add(btnLogin, c);

        add(p);
    }

    private void onLogin(ActionEvent e) {
        String username = txtUser.getText().trim();
        String password = new String(txtPass.getPassword());
        try {
            UserDAO ud = new UserDAO();
            User user = ud.login(username, password);
            if (user == null) throw new InvalidLoginException("Invalid username or password.");
            JOptionPane.showMessageDialog(this, "Welcome " + user.getUsername() + " (" + user.getRole() + ")");
            dispose();
            switch (user.getRole().toLowerCase()) {
                case "admin": new AdminDashboard().setVisible(true); break;
                case "staff": new StaffDashboard().setVisible(true); break;
                case "student": new StudentDashboard(user.getId()).setVisible(true); break;
                default: JOptionPane.showMessageDialog(this, "Unknown role: " + user.getRole());
            }
        } catch (InvalidLoginException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Login failed", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
