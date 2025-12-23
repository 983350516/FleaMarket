package com.example.fleamarket.servlet;
import com.example.fleamarket.dao.ItemDAO;
import com.example.fleamarket.dao.UserDAO;
import com.example.fleamarket.entity.Item;
import com.example.fleamarket.entity.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/sellerProfile")
public class SellerProfileServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 1. 权限拦截：游客不能看，必须先登录
        User currentUser = (User) req.getSession().getAttribute("currentUser");
        if (currentUser == null) {
            // 跳转到登录页，并告诉它登录完回首页或者哪里
            resp.sendRedirect("login.jsp");
            return;
        }

        // 2. 获取要查看的卖家ID
        String sellerIdStr = req.getParameter("id");
        if (sellerIdStr == null) {
            resp.sendRedirect(req.getContextPath() + "/");
            return;
        }
        int sellerId = Integer.parseInt(sellerIdStr);

        // 3. 查卖家信息
        UserDAO userDAO = new UserDAO();
        User seller = userDAO.getUserById(sellerId);

        // 4. 查该卖家发布的所有商品
        ItemDAO itemDAO = new ItemDAO();
        List<Item> sellerItems = itemDAO.getItemsBySellerId(sellerId);

        // 5. 传给页面
        req.setAttribute("seller", seller);
        req.setAttribute("sellerItems", sellerItems);

        req.getRequestDispatcher("seller_profile.jsp").forward(req, resp);
    }
}