package com.example.fleamarket.servlet;

import com.example.fleamarket.dao.ItemDAO;
import com.example.fleamarket.dao.UserDAO;
import com.example.fleamarket.entity.Item;
import com.example.fleamarket.entity.User;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/detail")
public class DetailServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String idStr = req.getParameter("id");
        if (idStr != null) {
            ItemDAO dao = new ItemDAO();
            Item item = dao.getItemById(Integer.parseInt(idStr));
            req.setAttribute("item", item);

            if (item != null) {
                UserDAO userDAO = new UserDAO();
                User seller = userDAO.getUserById(item.getSellerId());
                req.setAttribute("seller", seller); // 把卖家对象传给页面
            }

        }
        req.getRequestDispatcher("detail.jsp").forward(req, resp);
    }
}