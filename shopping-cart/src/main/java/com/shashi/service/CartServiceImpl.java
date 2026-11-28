package com.shashi.service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import com.shashi.beans.CartBean;
import com.shashi.beans.ProductBean;
import com.shashi.utility.DBUtil;

public class CartServiceImpl {

    public int getCartCount(String userEmail) {
        if (userEmail == null || userEmail.trim().isEmpty()) {
            return 0;
        }
        String sql = "SELECT COALESCE(SUM(quantity), 0) AS total FROM cart WHERE user_email = ?";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, userEmail);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("total");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    public String addToCart(String userEmail, String prodId, int qtyToAdd) {
        if (userEmail == null || prodId == null || qtyToAdd <= 0) {
            return "Invalid cart request!";
        }
        ProductBean product = new ProductServiceImpl().getProductById(prodId);
        if (product == null) {
            return "Product not found!";
        }
        if (product.getProdQuantity() < qtyToAdd) {
            return "Insufficient stock available!";
        }

        String selectSql = "SELECT quantity FROM cart WHERE user_email = ? AND prod_id = ?";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(selectSql)) {
            ps.setString(1, userEmail);
            ps.setString(2, prodId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    int newQty = rs.getInt("quantity") + qtyToAdd;
                    return updateProductToCart(userEmail, prodId, newQty);
                }
            }
            String insertSql = "INSERT INTO cart (user_email, prod_id, quantity) VALUES (?, ?, ?)";
            try (PreparedStatement ins = con.prepareStatement(insertSql)) {
                ins.setString(1, userEmail);
                ins.setString(2, prodId);
                ins.setInt(3, qtyToAdd);
                return ins.executeUpdate() > 0 ? "Added to cart!" : "Could not add to cart!";
            }
        } catch (Exception e) {
            e.printStackTrace();
            return "Error: " + e.getMessage();
        }
    }

    public String updateProductToCart(String userEmail, String prodId, int newQty) {
        if (newQty <= 0) {
            String delSql = "DELETE FROM cart WHERE user_email = ? AND prod_id = ?";
            try (Connection con = DBUtil.getConnection();
                 PreparedStatement ps = con.prepareStatement(delSql)) {
                ps.setString(1, userEmail);
                ps.setString(2, prodId);
                ps.executeUpdate();
                return "Item removed from cart.";
            } catch (Exception e) {
                e.printStackTrace();
                return "Error: " + e.getMessage();
            }
        }

        ProductBean product = new ProductServiceImpl().getProductById(prodId);
        if (product != null && newQty > product.getProdQuantity()) {
            return "Only " + product.getProdQuantity() + " unit(s) available in stock!";
        }

        String updSql = "UPDATE cart SET quantity = ? WHERE user_email = ? AND prod_id = ?";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(updSql)) {
            ps.setInt(1, newQty);
            ps.setString(2, userEmail);
            ps.setString(3, prodId);
            return ps.executeUpdate() > 0 ? "Cart updated!" : "Failed to update cart!";
        } catch (Exception e) {
            e.printStackTrace();
            return "Error: " + e.getMessage();
        }
    }

    public List<CartBean> getCartItems(String userEmail) {
        List<CartBean> items = new ArrayList<>();
        String sql = "SELECT user_email, prod_id, quantity FROM cart WHERE user_email = ?";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, userEmail);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    items.add(new CartBean(rs.getString("user_email"), rs.getString("prod_id"), rs.getInt("quantity")));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return items;
    }

    public void clearCart(Connection con, String userEmail) throws Exception {
        String sql = "DELETE FROM cart WHERE user_email = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, userEmail);
            ps.executeUpdate();
        }
    }
}