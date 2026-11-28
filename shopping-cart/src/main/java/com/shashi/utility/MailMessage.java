package com.shashi.utility;

public class MailMessage {
    public static String buildOrderConfirmation(String customerName, String orderId, double amount) {
        return "Hello " + customerName + ", your order (" + orderId + ") for ₹"
                + String.format("%.2f", amount) + " has been placed with Elysian Electronics.";
    }

    public static String buildShipmentNotification(String customerName, String orderId) {
        return "Hello " + customerName + ", your order (" + orderId + ") has been shipped.";
    }
}