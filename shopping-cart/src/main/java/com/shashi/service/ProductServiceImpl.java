package com.shashi.service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import com.shashi.beans.ProductBean;
import com.shashi.utility.DBUtil;

public class ProductServiceImpl {

    public String addProduct(ProductBean product) {
        String sql = "INSERT INTO products (prod_id, prod_name, prod_type, prod_info, prod_price, prod_quantity, prod_image) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, product.getProdId());
            ps.setString(2, product.getProdName());
            ps.setString(3, product.getProdType());
            ps.setString(4, product.getProdInfo());
            ps.setDouble(5, product.getProdPrice());
            ps.setInt(6, product.getProdQuantity());
            ps.setBytes(7, product.getProdImage());
            return ps.executeUpdate() > 0 ? "Product Added Successfully!" : "Failed to Add Product!";
        } catch (Exception e) {
            e.printStackTrace();
            return "Error: " + e.getMessage();
        }
    }

    public String updateProduct(ProductBean product) {
        boolean hasImage = product.getProdImage() != null && product.getProdImage().length > 0;
        String sql = hasImage
                ? "UPDATE products SET prod_name=?, prod_type=?, prod_info=?, prod_price=?, prod_quantity=?, prod_image=? WHERE prod_id=?"
                : "UPDATE products SET prod_name=?, prod_type=?, prod_info=?, prod_price=?, prod_quantity=? WHERE prod_id=?";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, product.getProdName());
            ps.setString(2, product.getProdType());
            ps.setString(3, product.getProdInfo());
            ps.setDouble(4, product.getProdPrice());
            ps.setInt(5, product.getProdQuantity());
            if (hasImage) {
                ps.setBytes(6, product.getProdImage());
                ps.setString(7, product.getProdId());
            } else {
                ps.setString(6, product.getProdId());
            }
            return ps.executeUpdate() > 0 ? "Product Updated Successfully!" : "Product Not Found!";
        } catch (Exception e) {
            e.printStackTrace();
            return "Error: " + e.getMessage();
        }
    }

    public String removeProduct(String prodId) {
        String sql = "DELETE FROM products WHERE prod_id = ?";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, prodId);
            return ps.executeUpdate() > 0 ? "Product Removed Successfully!" : "Product Not Found!";
        } catch (Exception e) {
            e.printStackTrace();
            return "Cannot remove product (may be referenced by existing orders).";
        }
    }

    public ProductBean getProductById(String prodId) {
        String sql = "SELECT prod_id, prod_name, prod_type, prod_info, prod_price, prod_quantity, prod_image FROM products WHERE prod_id = ?";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, prodId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<ProductBean> getAllProducts() {
        List<ProductBean> list = new ArrayList<>();
        String sql = "SELECT prod_id, prod_name, prod_type, prod_info, prod_price, prod_quantity, prod_image FROM products";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<ProductBean> searchOrFilterProducts(String search, String type) {
        List<ProductBean> list = new ArrayList<>();
        StringBuilder sql = new StringBuilder(
                "SELECT prod_id, prod_name, prod_type, prod_info, prod_price, prod_quantity, prod_image FROM products WHERE 1=1");
        List<String> params = new ArrayList<>();

        if (type != null && !type.trim().isEmpty()) {
            sql.append(" AND LOWER(prod_type) = LOWER(?)");
            params.add(type.trim());
        }
        if (search != null && !search.trim().isEmpty()) {
            sql.append(" AND (LOWER(prod_name) LIKE ? OR LOWER(prod_info) LIKE ? OR LOWER(prod_type) LIKE ?)");
            String pattern = "%" + search.trim().toLowerCase() + "%";
            params.add(pattern);
            params.add(pattern);
            params.add(pattern);
        }

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql.toString())) {
            for (int i = 0; i < params.size(); i++) {
                ps.setString(i + 1, params.get(i));
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRow(rs));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public byte[] getProductImage(String prodId) {
        String sql = "SELECT prod_image FROM products WHERE prod_id = ?";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, prodId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getBytes("prod_image");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    private ProductBean mapRow(ResultSet rs) throws Exception {
        return new ProductBean(
                rs.getString("prod_id"),
                rs.getString("prod_name"),
                rs.getString("prod_type"),
                rs.getString("prod_info"),
                rs.getDouble("prod_price"),
                rs.getInt("prod_quantity"),
                rs.getBytes("prod_image")
        );
    }
}