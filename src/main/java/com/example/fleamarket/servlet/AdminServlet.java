package com.example.fleamarket.servlet;

import com.example.fleamarket.dao.ItemDAO;
import com.example.fleamarket.dao.UserDAO;
import com.example.fleamarket.entity.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/admin")
public class AdminServlet extends HttpServlet {
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 1. 权限拦截：必须是管理员 (role=1)
        User user = (User) req.getSession().getAttribute("currentUser");
        if (user == null || user.getRole() != 1) {
            resp.sendRedirect("login.jsp");
            return;
        }

        String action = req.getParameter("action");
        if (action == null) action = "users"; // 默认显示用户管理

        UserDAO userDAO = new UserDAO();
        ItemDAO itemDAO = new ItemDAO();

        switch (action) {
            case "users": // 查看所有用户
                req.setAttribute("userList", userDAO.getAllUsers());
                req.setAttribute("viewType", "users"); // 告诉 JSP 显示哪个表格
                req.getRequestDispatcher("admin_dashboard.jsp").forward(req, resp);
                break;

            case "items": // 查看所有商品
                req.setAttribute("itemList", itemDAO.getAllItemsForAdmin());
                req.setAttribute("viewType", "items");
                req.getRequestDispatcher("admin_dashboard.jsp").forward(req, resp);
                break;

            case "resetPwd": // 重置密码
                int resetId = Integer.parseInt(req.getParameter("id"));
                userDAO.resetPassword(resetId);
                resp.sendRedirect("admin?action=users&msg=reset_ok");
                break;

            case "deleteUser": // 删除用户
                int delId = Integer.parseInt(req.getParameter("id"));
                userDAO.deleteUser(delId);
                resp.sendRedirect("admin?action=users&msg=del_ok");
                break;
        }
    }
}