package dao;

import java.sql.*;
import util.DBConnection;

public class WalletDAO {

    // ✅ 1. Create wallet for a new user
    public boolean createWallet(int userId) {

        String sql = "INSERT INTO wallet (user_id, balance) VALUES (?, 0)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            return ps.executeUpdate() == 1;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // ✅ 2. Add money to wallet
    public boolean addMoney(int userId, double amount) {

        String sql = "UPDATE wallet SET balance = balance + ? WHERE user_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, amount);
            ps.setInt(2, userId);

            return ps.executeUpdate() == 1;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // Get balance
    public double getBalance(Connection con, int userId) throws SQLException {
        String sql = "SELECT balance FROM wallet WHERE user_id=?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getDouble("balance");
            }
        }
        return -1; // wallet not found
    }

    // Update balance
    public boolean updateBalance(Connection con, int userId, double amount) throws SQLException {
        String sql = "UPDATE wallet SET balance = balance + ? WHERE user_id=?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setDouble(1, amount);
            ps.setInt(2, userId);
            return ps.executeUpdate() == 1;
        }
    }
}
