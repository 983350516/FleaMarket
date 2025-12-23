package com.example.fleamarket.dao;

import com.example.fleamarket.entity.Item;
import com.example.util.DBUtil;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ItemDAO {

    // 查询所有状态为 0 (在售) 的商品
    public List<Item> getAllOnSaleItems() {
        List<Item> list = new ArrayList<>();

        // 联表查询：我们需要从 items 表拿商品信息，从 users 表拿卖家的名字
        String sql = "SELECT i.*, u.username as seller_name FROM items i " +
                "JOIN users u ON i.seller_id = u.id " +
                "WHERE i.status = 0 " +
                "ORDER BY i.publish_time DESC"; // 按发布时间倒序，新的在前面

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Item item = new Item();
                item.setId(rs.getInt("id"));
                item.setName(rs.getString("name"));
                item.setPrice(rs.getBigDecimal("price"));
                item.setDescription(rs.getString("description"));
                item.setImageUrl(rs.getString("image_url"));
                item.setSellerId(rs.getInt("seller_id"));
                item.setPublishTime(rs.getTimestamp("publish_time"));

                // 将联表查出来的卖家名字存进去
                item.setSellerName(rs.getString("seller_name"));

                list.add(item);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
    // --- 新增代码：发布商品 ---
    public boolean addItem(Item item) {
        // 修改了 SQL，增加了 category
        String sql = "INSERT INTO items(name, price, description, image_url, seller_id, status, category) VALUES(?, ?, ?, ?, ?, 0, ?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, item.getName());
            ps.setBigDecimal(2, item.getPrice());
            ps.setString(3, item.getDescription());
            ps.setString(4, item.getImageUrl());
            ps.setInt(5, item.getSellerId());
            // 新增第6个参数
            ps.setString(6, item.getCategory());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); }
        return false;
    }
    // --- 新增代码：根据ID查询单个商品 (用于修改前的数据回显) ---
    // --- 修改后：根据ID查询单个商品 (修复了卖家和时间不显示的问题) ---
    public Item getItemById(int id) {
        // 修改 SQL：使用 JOIN 联表查询，同时查出商品信息和卖家用户名
        String sql = "SELECT i.*, u.username as seller_name FROM items i " +
                "JOIN users u ON i.seller_id = u.id " +
                "WHERE i.id = ?";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Item item = new Item();
                item.setId(rs.getInt("id"));
                item.setName(rs.getString("name"));
                item.setPrice(rs.getBigDecimal("price"));
                item.setDescription(rs.getString("description"));
                item.setImageUrl(rs.getString("image_url"));
                item.setStatus(rs.getInt("status"));
                item.setSellerId(rs.getInt("seller_id"));

                // ↓↓↓↓↓这里是修复的关键↓↓↓↓↓
                item.setCategory(rs.getString("category"));           // 1. 设置分类
                item.setPublishTime(rs.getTimestamp("publish_time")); // 2. 设置发布时间
                item.setSellerName(rs.getString("seller_name"));      // 3. 设置卖家名字
                // ↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑

                return item;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // --- 新增代码：更新商品 ---
    // --- 修改后：更新商品 (增加了 category 字段) ---
    public boolean updateItem(Item item) {
        String sql;
        // 根据是否更新图片，决定 SQL 语句
        if (item.getImageUrl() != null) {
            // 有新图，更新 5 个字段
            sql = "UPDATE items SET name=?, price=?, description=?, image_url=?, category=? WHERE id=?";
        } else {
            // 无新图，更新 4 个字段
            sql = "UPDATE items SET name=?, price=?, description=?, category=? WHERE id=?";
        }

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, item.getName());
            ps.setBigDecimal(2, item.getPrice());
            ps.setString(3, item.getDescription());

            if (item.getImageUrl() != null) {
                ps.setString(4, item.getImageUrl());
                ps.setString(5, item.getCategory()); // 设置分类
                ps.setInt(6, item.getId());
            } else {
                ps.setString(4, item.getCategory()); // 设置分类
                ps.setInt(5, item.getId());
            }
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // --- 新增代码：删除商品 ---
    public boolean deleteItem(int id) {
        String sql = "DELETE FROM items WHERE id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    // --- 新增代码：根据卖家ID查询该用户发布的所有商品 ---
    public List<Item> getItemsBySellerId(int sellerId) {
        List<Item> list = new ArrayList<>();
        // 这里不加 status=0，因为用户在个人中心应该能看到自己所有的历史记录
        String sql = "SELECT * FROM items WHERE seller_id = ? ORDER BY publish_time DESC";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, sellerId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Item item = new Item();
                item.setId(rs.getInt("id"));
                item.setName(rs.getString("name"));
                item.setPrice(rs.getBigDecimal("price"));
                item.setDescription(rs.getString("description"));
                item.setImageUrl(rs.getString("image_url"));
                item.setStatus(rs.getInt("status")); // 获取状态，方便显示“已售出”
                item.setSellerId(rs.getInt("seller_id"));
                // item.setSellerName(...) // 这里不需要设名字，因为肯定就是用户自己
                list.add(item);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
    // --- 新增：获取系统中所有商品 (管理员用，不分状态，不分人) ---
    public List<Item> getAllItemsForAdmin() {
        List<Item> list = new ArrayList<>();
        String sql = "SELECT i.*, u.username as seller_name FROM items i " +
                "JOIN users u ON i.seller_id = u.id " +
                "ORDER BY i.publish_time DESC";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Item item = new Item();
                item.setId(rs.getInt("id"));
                item.setName(rs.getString("name"));
                item.setPrice(rs.getBigDecimal("price"));
                item.setDescription(rs.getString("description"));
                item.setImageUrl(rs.getString("image_url"));
                item.setStatus(rs.getInt("status"));
                item.setSellerId(rs.getInt("seller_id"));
                item.setSellerName(rs.getString("seller_name"));
                list.add(item);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }
    // --- 新增：超级查询 (支持 搜索关键词 + 分类筛选) ---
    public List<Item> searchItems(String keyword, String category) {
        List<Item> list = new ArrayList<>();

        // 基础 SQL：只查在售的 (status=0)
        String sql = "SELECT i.*, u.username as seller_name FROM items i " +
                "JOIN users u ON i.seller_id = u.id " +
                "WHERE i.status = 0";

        // 动态拼接 SQL
        if (keyword != null && !keyword.trim().isEmpty()) {
            sql += " AND i.name LIKE ?"; // 模糊搜索
        }
        if (category != null && !category.trim().isEmpty()) {
            sql += " AND i.category = ?"; // 精确筛选
        }
        sql += " ORDER BY i.publish_time DESC";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            int index = 1;
            if (keyword != null && !keyword.trim().isEmpty()) {
                ps.setString(index++, "%" + keyword + "%"); // 加上 % 实现模糊匹配
            }
            if (category != null && !category.trim().isEmpty()) {
                ps.setString(index++, category);
            }

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Item item = new Item();
                // 封装基础信息
                item.setId(rs.getInt("id"));
                item.setName(rs.getString("name"));
                item.setPrice(rs.getBigDecimal("price"));
                item.setDescription(rs.getString("description"));
                item.setImageUrl(rs.getString("image_url"));
                item.setSellerId(rs.getInt("seller_id"));
                item.setSellerName(rs.getString("seller_name"));
                item.setStatus(rs.getInt("status"));
                // 封装新字段
                item.setCategory(rs.getString("category"));
                list.add(item);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    // --- 新增：更新商品状态 (用于标记已售出) ---
    public boolean updateStatus(int itemId, int newStatus) {
        String sql = "UPDATE items SET status = ? WHERE id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, newStatus);
            ps.setInt(2, itemId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); }
        return false;
    }
}