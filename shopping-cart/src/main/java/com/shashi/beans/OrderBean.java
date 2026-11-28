package com.shashi.beans;

import java.io.Serializable;

public class OrderBean implements Serializable {
    private String orderId;
    private String userEmail;
    private String prodId;
    private int quantity;
    private double amount;
    private int shipped;

    public OrderBean() {
    }

    public OrderBean(String orderId, String userEmail, String prodId,
                     int quantity, double amount, int shipped) {
        this.orderId = orderId;
        this.userEmail = userEmail;
        this.prodId = prodId;
        this.quantity = quantity;
        this.amount = amount;
        this.shipped = shipped;
    }

    public String getOrderId() { return orderId; }
    public void setOrderId(String orderId) { this.orderId = orderId; }
    public String getUserEmail() { return userEmail; }
    public void setUserEmail(String userEmail) { this.userEmail = userEmail; }
    public String getProdId() { return prodId; }
    public void setProdId(String prodId) { this.prodId = prodId; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
    public int getShipped() { return shipped; }
    public void setShipped(int shipped) { this.shipped = shipped; }
}