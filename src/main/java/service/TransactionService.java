package service;

import dao.TransactionDAO;
import dao.WalletDAO;
import model.Transaction;
import util.AESUtil;
import util.DBConnection;

import java.sql.Connection;
import java.util.UUID;

public class TransactionService {

    private WalletDAO walletDAO = new WalletDAO();
    private TransactionDAO transactionDAO = new TransactionDAO();

    public boolean transferMoney(int senderId, int receiverId, double amount) {

        if (amount <= 0 || senderId == receiverId) {
            return false;
        }

        Connection con = null;

        try {
            con = DBConnection.getConnection();
            con.setAutoCommit(false);

            double senderBalance = walletDAO.getBalance(con, senderId);
            if (senderBalance < amount) {
                throw new Exception("Insufficient balance");
            }

            if (!walletDAO.updateBalance(con, senderId, -amount)) {
                throw new Exception("Debit failed");
            }

            if (!walletDAO.updateBalance(con, receiverId, amount)) {
                throw new Exception("Credit failed");
            }

            Transaction txn = new Transaction();
            txn.setTransactionId(UUID.randomUUID().toString());
            txn.setSenderId(senderId);
            txn.setReceiverId(receiverId);
            txn.setEncryptedAmount(AESUtil.encrypt(String.valueOf(amount)));
            txn.setStatus("SUCCESS");

            transactionDAO.saveTransaction(con, txn);

            con.commit();
            return true;

        } catch (Exception e) {
            try {
                if (con != null) con.rollback();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
            System.out.println("Transaction failed: " + e.getMessage());
        }
        return false;
    }
}
