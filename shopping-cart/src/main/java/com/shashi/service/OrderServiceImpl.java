package com.shashi.service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import com.shashi.beans.CartBean;
import com.shashi.beans.OrderBean;
import com.shashi.beans.ProductBean;
import com.shashi.beans.TransactionBean;
import com.shashi.utility.DBUtil;
import com.shashi.utility.IDUtil;

public class OrderServiceImpl {

    public String placeOrder(String userEmail, double paidAmount) {
        CartServiceImpl cartService = new CartServiceImpl();
        ProductServiceImpl productService = new ProductServiceImpl();
        List<CartBean> cartItems = cartService.getCartItems(userEmail);

        if (cartItems.isEmpty()) {
            return "Your cart is empty!";
        }

        Connection con = null;
        try {
            con = DBUtil.getConnection();
            con.setAutoCommit(false);

            double computedTotal = 0.0;
            for (CartBean item : cartItems) {
                ProductBean prod = productService.getProductById(item.getProdId());
                if (prod == null || prod.getProdQuantity() < item.getQuantity()) {
                    con.rollback();
                    return "Insufficient stock for product: " + (prod != null ? prod.getProdName() : item.getProdId());
                }
                computedTotal += prod.getProdPrice() * item.getQuantity();
            }

            double finalAmount = paidAmount > 0 ? paidAmount : computedTotal;
            String txnId = IDUtil.generateTransactionId();
            String orderId = IDUtil.generateOrderId();

            String txSql = "INSERT INTO transactions (transaction_id, user_email, amount) VALUES (?, ?, ?)";
            try (PreparedStatement txPs = con.prepareStatement(txSql)) {
                txPs.setString(1, txnId);
                txPs.setString(2, userEmail);
                txPs.setDouble(3, finalAmount);
                txPs.executeUpdate();
            }

            String ordSql = "INSERT INTO orders (order_id, user_email, prod_id, quantity, amount, shipped) VALUES (?, ?, ?, ?, ?, 0)";
            String stockSql = "UPDATE products SET prod_quantity = prod_quantity - ? WHERE prod_id = ?";

            for (CartBean item : cartItems) {
                ProductBean prod = productService.getProductById(item.getProdId());
                double lineAmount = prod.getProdPrice() * item.getQuantity();
                String itemOrderId = orderId + "_" + item.getProdId();

                try (PreparedStatement ordPs = con.prepareStatement(ordSql);
                     PreparedStatement stkPs = con.prepareStatement(stockSql)) {
                    ordPs.setString(1, itemOrderId);
                    ordPs.setString(2, userEmail);
                    ordPs.setString(3, item.getProdId());
                    ordPs.setInt(4, item.getQuantity());
                    ordPs.setDouble(5, lineAmount);
                    ordPs.executeUpdate();

                    stkPs.setInt(1, item.getQuantity());
                    stkPs.setString(2, item.getProdId());
                    stkPs.executeUpdate();
                }
            }

            cartService.clearCart(con, userEmail);
            con.commit();
            return "Order Placed Successfully! Transaction ID: " + txnId;
        } catch (Exception e) {
            if (con != null) {
                try { con.rollback(); } catch (Exception ignored) {}
            }
            e.printStackTrace();
            return "Order Failed: " + e.getMessage();
        } finally {
            if (con != null) {
                try { con.setAutoCommit(true); con.close(); } catch (Exception ignored) {}
            }
        }
    }

    public List<OrderBean> getOrdersByUser(String userEmail) {
        List<OrderBean> list = new ArrayList<>();
        String sql = "SELECT order_id, user_email, prod_id, quantity, amount, shipped FROM orders WHERE user_email = ?";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, userEmail);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapOrder(rs));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<OrderBean> getOrdersByShipmentStatus(int shippedStatus) {
        List<OrderBean> list = new ArrayList<>();
        String sql = "SELECT order_id, user_email, prod_id, quantity, amount, shipped FROM orders WHERE shipped = ?";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, shippedStatus);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapOrder(rs));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public String shipOrder(String orderId) {
        String sql = "UPDATE orders SET shipped = 1 WHERE order_id = ?";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, orderId);
            return ps.executeUpdate() > 0 ? "Order Shipped (" + orderId + ")!" : "Order Not Found!";
        } catch (Exception e) {
            e.printStackTrace();
            return "Error: " + e.getMessage();
        }
    }

    public List<TransactionBean> getTransactionsByUser(String userEmail) {
        List<TransactionBean> list = new ArrayList<>();
        String sql = "SELECT transaction_id, user_email, amount, trans_time FROM transactions WHERE user_email = ? ORDER BY trans_time DESC";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, userEmail);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new TransactionBean(
                            rs.getString("transaction_id"),
                            rs.getString("user_email"),
                            rs.getDouble("amount"),
                            rs.getTimestamp("trans_time")
                    ));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    private OrderBean mapOrder(ResultSet rs) throws Exception {
        return new OrderBean(
                rs.getString("order_id"),
                rs.getString("user_email"),
                rs.getString("prod_id"),
                rs.getInt("quantity"),
                rs.getDouble("amount"),
                rs.getInt("shipped")
        );
    }
}