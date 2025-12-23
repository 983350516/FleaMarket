package com.example.fleamarket.dao;


import com.example.fleamarket.entity.User;
import com.example.util.DBUtil;
import java.sql.*;

public class UserDAO {

    // 1. 登录验证：根据用户名和密码查找用户
    public User login(String username, String password) {
        String sql = "SELECT * FROM users WHERE username = ? AND password = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                User user = new User();
                user.setId(rs.getInt("id"));
                user.setUsername(rs.getString("username"));
                user.setPassword(rs.getString("password"));
                user.setContact(rs.getString("contact"));
                user.setRole(rs.getInt("role"));
                return user;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null; // 没查到，登录失败
    }

    // 2. 注册新用户
    public boolean register(User user) {
        String sql = "INSERT INTO users(username, password, contact, role) VALUES(?, ?, ?, ?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, user.getUsername());
            ps.setString(2, user.getPassword());
            ps.setString(3, user.getContact());
            ps.setInt(4, 0); // 默认为普通用户
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false; // 注册失败（比如用户名重复）
    }
    // --- 新增代码：更新用户信息 ---
    public boolean updateUser(User user) {
        String sql = "UPDATE users SET contact=?, password=? WHERE id=?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, user.getContact());
            ps.setString(2, user.getPassword());
            ps.setInt(3, user.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    // --- 新增：获取所有普通用户列表 (管理员用) ---
    public java.util.List<User> getAllUsers() {
        java.util.List<User> list = new java.util.ArrayList<>();
        // 只查询 role=0 的普通用户，管理员不应该删除管理员
        String sql = "SELECT * FROM users WHERE role = 0";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                User user = new User();
                user.setId(rs.getInt("id"));
                user.setUsername(rs.getString("username"));
                user.setPassword(rs.getString("password"));
                user.setContact(rs.getString("contact"));
                user.setRole(rs.getInt("role"));
                list.add(user);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    // --- 新增：重置用户密码为 123456 ---
    public boolean resetPassword(int id) {
        String sql = "UPDATE users SET password = '123456' WHERE id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); }
        return false;
    }

    // --- 新增：删除用户 (级联删除：先删他的商品，再删人) ---
    public boolean deleteUser(int id) {
        Connection conn = null;
        try {
            conn = DBUtil.getConnection();
            conn.setAutoCommit(false); // 开启事务

            // 1. 先删除该用户发布的所有商品
            String sqlItems = "DELETE FROM items WHERE seller_id = ?";
            try (PreparedStatement ps1 = conn.prepareStatement(sqlItems)) {
                ps1.setInt(1, id);
                ps1.executeUpdate();
            }

            // 2. 再删除用户自己
            String sqlUser = "DELETE FROM users WHERE id = ?";
            try (PreparedStatement ps2 = conn.prepareStatement(sqlUser)) {
                ps2.setInt(1, id);
                ps2.executeUpdate();
            }

            conn.commit(); // 提交事务
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            try { if(conn != null) conn.rollback(); } catch (SQLException ex) {} // 回滚
        } finally {
            try { if(conn != null) conn.close(); } catch (SQLException ex) {}
        }
        return false;
    }
    // --- 新增：根据ID查询用户详情 (用于详情页显示卖家联系方式) ---
    public User getUserById(int id) {
        String sql = "SELECT * FROM users WHERE id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                User user = new User();
                user.setId(rs.getInt("id"));
                user.setUsername(rs.getString("username"));
                user.setContact(rs.getString("contact"));
                // 密码就不查了，安全起见
                return user;
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }
}