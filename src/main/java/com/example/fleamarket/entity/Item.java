package com.example.fleamarket.entity;

import java.math.BigDecimal;
import java.sql.Timestamp;

public class Item {
    private int id;
    private String name;
    private BigDecimal price;
    private String description;
    private String imageUrl;
    private int status;
    private int sellerId;
    private Timestamp publishTime;

    // 额外字段：卖家名字（数据库表里没有，但为了显示方便我们要在代码里加上）
    private String sellerName;
    private String category;
    // 无参构造
    public Item() {}

    // Getter 和 Setter 方法
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public int getStatus() { return status; }
    public void setStatus(int status) { this.status = status; }

    public int getSellerId() { return sellerId; }
    public void setSellerId(int sellerId) { this.sellerId = sellerId; }

    public Timestamp getPublishTime() { return publishTime; }
    public void setPublishTime(Timestamp publishTime) { this.publishTime = publishTime; }

    public String getSellerName() { return sellerName; }
    public void setSellerName(String sellerName) { this.sellerName = sellerName; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
}