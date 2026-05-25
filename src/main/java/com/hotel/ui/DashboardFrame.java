package com.hotel.ui;
import javax.swing.*;
import java.awt.*;
public class DashboardFrame extends JFrame {
    public DashboardFrame() {
        setTitle("Dashboard");
        setSize(500, 300);
        setLocationRelativeTo(null);
        JPanel panel = new JPanel();
        JButton roomButton = new JButton("View Rooms");
        JButton customerButton = new JButton("View Customers");
        roomButton.addActionListener(e -> {
            new RoomFrame().setVisible(true);
        });
        customerButton.addActionListener(e -> {
            new CustomerFrame().setVisible(true);
        });
        panel.add(roomButton);
        panel.add(customerButton);
        add(panel, BorderLayout.CENTER);
    }
}