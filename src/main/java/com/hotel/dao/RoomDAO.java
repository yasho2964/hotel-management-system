package com.hotel.dao;
import com.hotel.database.DBConnection;
import com.hotel.model.Room;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
public class RoomDAO {
    public boolean addRoom(Room room) {
        String sql = "INSERT INTO rooms(room_number, room_type, price, status) VALUES(?,?,?,?)";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, room.getRoomNumber());
            statement.setString(2, room.getRoomType());
            statement.setDouble(3, room.getPrice());
            statement.setString(4, room.getStatus());
            return statement.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    public List<Room> getAllRooms() {
        List<Room> rooms = new ArrayList<>();
        String sql = "SELECT * FROM rooms";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                Room room = new Room();
                room.setId(resultSet.getInt("id"));
                room.setRoomNumber(resultSet.getString("room_number"));
                room.setRoomType(resultSet.getString("room_type"));
                room.setPrice(resultSet.getDouble("price"));
                room.setStatus(resultSet.getString("status"));
                rooms.add(room);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return rooms;
    }
}

