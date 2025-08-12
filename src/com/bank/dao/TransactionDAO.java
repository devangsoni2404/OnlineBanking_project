package com.bank.dao;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TransactionDAO {
    public void logTransaction(int userId, String type, double amount) {
        try (Connection conn = DBConnection.getConnection()) {
            PreparedStatement ps = conn.prepareStatement("INSERT INTO transactions(user_id, type, amount) VALUES (?, ?, ?)");
            ps.setInt(1, userId);
            ps.setString(2, type);
            ps.setDouble(3, amount);
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }

    public List<String> getTransactions(int userId) {
        List<String> list = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection()) {
            PreparedStatement ps = conn.prepareStatement("SELECT * FROM transactions WHERE user_id=? ORDER BY date DESC");
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(rs.getString("date") + " - " + rs.getString("type") + " - " + rs.getDouble("amount"));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }
}
