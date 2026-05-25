package com.hotel.ui;
import com.hotel.dao.LoginDAO;
import javax.swing.*;
import java.awt.*;
public class LoginFrame extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;
    public LoginFrame() {
        setTitle("Hotel Management System");
        setSize(350, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
        panel.add(new JLabel("Username:"));
        usernameField = new JTextField();
        panel.add(usernameField);
        panel.add(new JLabel("Password:"));
        passwordField = new JPasswordField();
        panel.add(passwordField);
        JButton loginButton = new JButton("Login");
        panel.add(loginButton);
        loginButton.addActionListener(e -> login());
        add(panel);
    }
    private void login() {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());
        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please enter username and password");
            return;
        }
        LoginDAO dao = new LoginDAO();
        if (dao.validateLogin(username, password)) {
            JOptionPane.showMessageDialog(this,
                    "Login Successful");
            new DashboardFrame().setVisible(true);
            dispose();
        } else {
            JOptionPane.showMessageDialog(this,
                    "Invalid Credentials");
        }
    }
}
