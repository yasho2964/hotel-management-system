package com.hotel.ui;
import com.hotel.dao.CustomerDAO;
import com.hotel.model.Customer;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;
public class CustomerFrame extends JFrame {
    public CustomerFrame() {
        setTitle("Customers");
        setSize(600, 400);
        setLocationRelativeTo(null);
        String[] columns = {
                "ID",
                "Name",
                "Phone",
                "Email"
        };
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);
        CustomerDAO dao = new CustomerDAO();
        List<Customer> customers = dao.getAllCustomers();
        for (Customer customer : customers) {
            model.addRow(new Object[]{
                    customer.getId(),
                    customer.getName(),
                    customer.getPhone(),
                    customer.getEmail()
            });
        }
        JScrollPane pane = new JScrollPane(table);
        add(pane);
    }
}

