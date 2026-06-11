package dao;

import java.sql.*;
import java.util.*;
import model.Transaction;
import util.DBConnection;

public class TransactionDAO {

    // ✅ Save transaction (USED IN SEND MONEY)
    public boolean saveTransaction(Connection con, Transaction txn) throws SQLException {

        String sql = "INSERT INTO transactions " +
                     "(transaction_id, sender_id, receiver_id, encrypted_amount, status) " +
                     "VALUES (?,?,?,?,?)";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, txn.getTransactionId());
            ps.setInt(2, txn.getSenderId());
            ps.setInt(3, txn.getReceiverId());
            ps.setString(4, txn.getEncryptedAmount());
            ps.setString(5, txn.getStatus());

            return ps.executeUpdate() == 1;
        }
    }

    // ✅ Get transaction history for a user
    public List<Transaction> getTransactionsByUser(int userId) {

        List<Transaction> list = new ArrayList<>();

        String sql = "SELECT * FROM transactions " +
                     "WHERE sender_id = ? OR receiver_id = ? " +
                     "ORDER BY created_at DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setInt(2, userId);

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Transaction t = new Transaction();
                t.setTransactionId(rs.getString("transaction_id"));
                t.setSenderId(rs.getInt("sender_id"));
                t.setReceiverId(rs.getInt("receiver_id"));
                t.setEncryptedAmount(rs.getString("encrypted_amount"));
                t.setStatus(rs.getString("status"));
                t.setCreatedAt(rs.getTimestamp("created_at"));
                list.add(t);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
