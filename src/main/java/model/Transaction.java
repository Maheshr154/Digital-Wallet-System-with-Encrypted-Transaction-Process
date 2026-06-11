package model;

import java.sql.Timestamp;

public class Transaction {

    private String transactionId;
    private int senderId;
    private int receiverId;
    private String encryptedAmount;
    private String status;          // SUCCESS / FAILED / PENDING
    private Timestamp createdAt;

    // ✅ Default Constructor
    public Transaction() {}

    // ✅ Parameterized Constructor
    public Transaction(String transactionId, int senderId, int receiverId,
                       String encryptedAmount, String status, Timestamp createdAt) {
        this.transactionId = transactionId;
        this.senderId = senderId;
        this.receiverId = receiverId;
        this.encryptedAmount = encryptedAmount;
        this.status = status;
        this.createdAt = createdAt;
    }

    // ✅ Getters & Setters
    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public int getSenderId() {
        return senderId;
    }

    public void setSenderId(int senderId) {
        this.senderId = senderId;
    }

    public int getReceiverId() {
        return receiverId;
    }

    public void setReceiverId(int receiverId) {
        this.receiverId = receiverId;
    }

    public String getEncryptedAmount() {
        return encryptedAmount;
    }

    public void setEncryptedAmount(String encryptedAmount) {
        this.encryptedAmount = encryptedAmount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }
}
