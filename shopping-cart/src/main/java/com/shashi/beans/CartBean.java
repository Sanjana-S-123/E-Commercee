package com.shashi.beans;

import java.io.Serializable;

public class CartBean implements Serializable {
    private String userEmail;
    private String prodId;
    private int quantity;

    public CartBean() {
    }

    public CartBean(String userEmail, String prodId, int quantity) {
        this.userEmail = userEmail;
        this.prodId = prodId;
        this.quantity = quantity;
    }

    public String getUserEmail() { return userEmail; }
    public void setUserEmail(String userEmail) { this.userEmail = userEmail; }
    public String getProdId() { return prodId; }
    public void setProdId(String prodId) { this.prodId = prodId; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
}