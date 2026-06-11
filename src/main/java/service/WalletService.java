package service;

import dao.WalletDAO;
import util.DBConnection;

import java.sql.Connection;

public class WalletService {

    private WalletDAO walletDAO = new WalletDAO();

    // ✅ Add money to wallet (SAFE)
    public boolean addMoney(int userId, double amount) {

        if (amount <= 0) {
            return false;
        }

        Connection con = null;
        try {
            con = DBConnection.getConnection();
            return walletDAO.updateBalance(con, userId, amount);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // ✅ Get wallet balance
    public double getBalance(int userId) {

        Connection con = null;
        try {
            con = DBConnection.getConnection();
            return walletDAO.getBalance(con, userId);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0.0;
    }
}
