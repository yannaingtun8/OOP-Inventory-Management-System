package dao;

import model.ElectronicsItem;
import model.Item;
import model.NonPerishableItem;
import model.PerishableItem;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class InventoryDAO {
    public boolean addItem(Item item) {
        if (item == null) {
            return false;
        }

        String sql = "INSERT INTO inventory "
                + "(name, category, price, quantity, item_type, expiry_date, sub_category) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            setItemParameters(pstmt, item);
            return pstmt.executeUpdate() == 1;
        } catch (SQLException e) {
            printDatabaseError("adding item", e);
            return false;
        }
    }

    public boolean updateItem(Item item) {
        if (item == null || item.getId() <= 0) {
            return false;
        }

        String sql = "UPDATE inventory SET name = ?, category = ?, price = ?, "
                + "quantity = ?, item_type = ?, expiry_date = ?, sub_category = ? "
                + "WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            setItemParameters(pstmt, item);
            pstmt.setInt(8, item.getId());
            return pstmt.executeUpdate() == 1;
        } catch (SQLException e) {
            printDatabaseError("updating item", e);
            return false;
        }
    }

    public List<Item> getAllItems() {
        List<Item> items = new ArrayList<>();
        String sql = "SELECT id, name, category, price, quantity, item_type, "
                + "expiry_date, sub_category FROM inventory ORDER BY id";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                items.add(toItem(rs));
            }
        } catch (SQLException e) {
            printDatabaseError("loading inventory", e);
        }
        return items;
    }

    private void setItemParameters(PreparedStatement pstmt, Item item)
            throws SQLException {
        pstmt.setString(1, item.getName());
        pstmt.setString(2, item.getItemCategory());
        pstmt.setDouble(3, item.getPrice());
        pstmt.setInt(4, item.getQuantity());

        if (item instanceof PerishableItem) {
            PerishableItem perishable = (PerishableItem) item;
            pstmt.setString(5, "Perishable");
            pstmt.setDate(6, Date.valueOf(perishable.getExpiryDate()));
            pstmt.setNull(7, Types.VARCHAR);
        } else if (item instanceof NonPerishableItem) {
            NonPerishableItem nonPerishable = (NonPerishableItem) item;
            pstmt.setString(5, "Non-Perishable");
            pstmt.setNull(6, Types.DATE);
            pstmt.setString(7, nonPerishable.getSubCategory());
        } else if (item instanceof ElectronicsItem) {
            pstmt.setString(5, "Electronics");
            pstmt.setNull(6, Types.DATE);
            pstmt.setNull(7, Types.VARCHAR);
        } else {
            throw new SQLException("Unsupported item class: "
                    + item.getClass().getName());
        }
    }

    private Item toItem(ResultSet rs) throws SQLException {
        int id = rs.getInt("id");
        String name = rs.getString("name");
        double price = rs.getDouble("price");
        int quantity = rs.getInt("quantity");
        String itemType = rs.getString("item_type");

        if ("Perishable".equalsIgnoreCase(itemType)) {
            Date expiryDate = rs.getDate("expiry_date");
            return new PerishableItem(id, name, price, quantity,
                    expiryDate == null ? "" : expiryDate.toString());
        }
        if ("Non-Perishable".equalsIgnoreCase(itemType)) {
            return new NonPerishableItem(id, name, price, quantity,
                    rs.getString("sub_category"));
        }
        return new ElectronicsItem(id, name, price, quantity);
    }

    private void printDatabaseError(String operation, SQLException e) {
        System.err.println("Database error while " + operation + ": "
                + e.getMessage());
    }
}
