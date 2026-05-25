package com.hotel.ui;
import com.hotel.dao.RoomDAO;
import com.hotel.model.Room;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;
public class RoomFrame extends JFrame {
    public RoomFrame() {
        setTitle("Rooms");
        setSize(600, 400);
        setLocationRelativeTo(null);
        String[] columns = {
                "ID",
                "Room Number",
                "Type",
                "Price",
                "Status"
        };
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);
        RoomDAO dao = new RoomDAO();
        List<Room> rooms = dao.getAllRooms();
        for (Room room : rooms) {
            model.addRow(new Object[]{
                    room.getId(),
                    room.getRoomNumber(),
                    room.getRoomType(),
                    room.getPrice(),
                    room.getStatus()
            });
        }
        JScrollPane pane = new JScrollPane(table);
        add(pane);
    }
}


