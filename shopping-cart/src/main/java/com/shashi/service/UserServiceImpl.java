package com.shashi.service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import com.shashi.beans.UserBean;
import com.shashi.utility.DBUtil;

public class UserServiceImpl {

    public String registerUser(UserBean user) {
        if (isRegistered(user.getEmail())) {
            return "Email is already registered!";
        }
        String sql = "INSERT INTO users (email, name, mobile, address, pincode, password, role) VALUES (?, ?, ?, ?, ?, ?, 'customer')";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, user.getEmail());
            ps.setString(2, user.getName());
            ps.setString(3, user.getMobile());
            ps.setString(4, user.getAddress());
            ps.setString(5, user.getPincode());
            ps.setString(6, user.getPassword());
            int rows = ps.executeUpdate();
            return rows > 0 ? "Registration Successful! Please Login." : "Registration Failed!";
        } catch (Exception e) {
            e.printStackTrace();
            return "Error: " + e.getMessage();
        }
    }

    public boolean isRegistered(String email) {
        String sql = "SELECT 1 FROM users WHERE email = ?";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, email);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public String isValidCredential(String email, String password) {
        String sql = "SELECT password FROM users WHERE email = ?";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, email);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    String dbPass = rs.getString("password");
                    return dbPass.equals(password) ? "valid" : "Invalid Password!";
                }
                return "User not found! Please register first.";
            }
        } catch (Exception e) {
            e.printStackTrace();
            return "Database error: " + e.getMessage();
        }
    }

    public UserBean getUserByEmail(String email) {
        String sql = "SELECT email, name, mobile, address, pincode, password, role FROM users WHERE email = ?";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, email);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new UserBean(
                            rs.getString("email"),
                            rs.getString("name"),
                            rs.getString("mobile"),
                            rs.getString("address"),
                            rs.getString("pincode"),
                            rs.getString("password"),
                            rs.getString("role")
                    );
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}