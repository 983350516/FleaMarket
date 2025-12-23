package com.example.fleamarket.servlet;

import com.example.fleamarket.dao.ItemDAO;
import com.example.fleamarket.entity.Item;
import com.example.fleamarket.entity.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/profile")
public class ProfileServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 1. 检查登录
        User currentUser = (User) req.getSession().getAttribute("currentUser");
        if (currentUser == null) {
            resp.sendRedirect("login.jsp");
            return;
        }

        // 2. 查询该用户发布的所有商品
        ItemDAO dao = new ItemDAO();
        List<Item> myItems = dao.getItemsBySellerId(currentUser.getId());

        // 3. 存入 request
        req.setAttribute("myItems", myItems);

        // 4. 转发到 profile.jsp
        req.getRequestDispatcher("profile.jsp").forward(req, resp);
    }
}