package com.shashi.beans;

import java.io.Serializable;
import java.sql.Timestamp;

public class TransactionBean implements Serializable {
    private String transactionId;
    private String userEmail;
    private double amount;
    private Timestamp transTime;

    public TransactionBean() {
    }

    public TransactionBean(String transactionId, String userEmail,
                           double amount, Timestamp transTime) {
        this.transactionId = transactionId;
        this.userEmail = userEmail;
        this.amount = amount;
        this.transTime = transTime;
    }

    public String getTransactionId() { return transactionId; }
    public void setTransactionId(String transactionId) { this.transactionId = transactionId; }
    public String getUserEmail() { return userEmail; }
    public void setUserEmail(String userEmail) { this.userEmail = userEmail; }
    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
    public Timestamp getTransTime() { return transTime; }
    public void setTransTime(Timestamp transTime) { this.transTime = transTime; }
}