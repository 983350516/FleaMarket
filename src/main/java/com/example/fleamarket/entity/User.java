package com.example.fleamarket.entity;

public class User {
    private int id;
    private String username;
    private String password;
    private String contact;
    private int role; // 0:普通用户, 1:管理员

    public User() {}

    public User(String username, String password, String contact, int role) {
        this.username = username;
        this.password = password;
        this.contact = contact;
        this.role = role;
    }

    // Getter 和 Setter 方法
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getContact() { return contact; }
    public void setContact(String contact) { this.contact = contact; }
    public int getRole() { return role; }
    public void setRole(int role) { this.role = role; }
}