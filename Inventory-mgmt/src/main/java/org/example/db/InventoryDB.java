package org.example.db;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import static java.sql.DriverManager.getConnection;

public class InventoryDB {
    private static final String DB_URL = "jdbc:sqlite:inventory.db";

    public boolean createItem(String name, int quantity, String unit, double averageDailyConsumption, int lowThresholdLimit, String notes) {
        String sql = "INSERT INTO items (name, quantity, unit, averageDailyConsumption, lowThresholdLimit, notes, updatedTime) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = getConnection(DB_URL);
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, name);
            stmt.setInt(2, quantity);
            stmt.setString(3, unit);
            stmt.setDouble(4, averageDailyConsumption);
            stmt.setInt(5, lowThresholdLimit);
            stmt.setString(6, notes);
            stmt.setTimestamp(7, new Timestamp(System.currentTimeMillis()));
            return stmt.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean updateItem(Item item) {
        String sql = "UPDATE items SET name = ?, quantity = ?, unit = ?, averageDailyConsumption = ?, lowThresholdLimit = ?, notes = ?, updatedTime = ? WHERE id = ?";
        try (Connection conn = getConnection(DB_URL);
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, item.getName());
            stmt.setInt(2, item.getQuantity());
            stmt.setString(3, item.getUnit());
            stmt.setDouble(4, item.getAverageDailyConsumption());
            stmt.setInt(5, item.getLowThresholdLimit());
            stmt.setString(6, item.getNotes());
            stmt.setTimestamp(7,  new Timestamp(System.currentTimeMillis()));
            stmt.setLong(8, item.getId());
            return stmt.executeUpdate() >= 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }


    public boolean deleteItemById(long id) {
        String sql = "DELETE FROM items WHERE id = ?";
        try (Connection conn = getConnection(DB_URL);
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, id);
            return stmt.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // Add this method to your InventoryDB class
    public boolean deleteAllItems() {
        String sql = "DELETE FROM items";

        try (Connection conn = getConnection(DB_URL);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            int rowsAffected = stmt.executeUpdate();
            return true; // Return true if no exception occurred

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }



    public boolean updateItemQuantity(long id, int quantity) {
        String sql = "UPDATE items SET quantity = ? WHERE id = ?";
        try (Connection conn = getConnection(DB_URL);
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, quantity);
            stmt.setLong(2, id);
            return stmt.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }


    public List<Item> getAllItems() {
        String sql = "SELECT * FROM items";
        List<Item> items = new ArrayList<>();
        try (Connection conn = getConnection(DB_URL);
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Item item = new Item(
                        rs.getLong("id"),
                        rs.getString("name"),
                        rs.getInt("quantity"),
                        rs.getString("unit"),
                        rs.getDouble("averageDailyConsumption"),
                        rs.getInt("lowThresholdLimit"),
                        rs.getString("notes"),
                        rs.getLong("updatedTime")
                );
                items.add(item);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return items;
    }


    public Item getItemById(long id) {
        String sql = "SELECT * FROM items WHERE id = ?";
        try (Connection conn = getConnection(DB_URL);
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Item(
                            rs.getLong("id"),
                            rs.getString("name"),
                            rs.getInt("quantity"),
                            rs.getString("unit"),
                            rs.getDouble("averageDailyConsumption"),
                            rs.getInt("lowThresholdLimit"),
                            rs.getString("notes"),
                            rs.getLong("updatedTime")
                    );
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

}
