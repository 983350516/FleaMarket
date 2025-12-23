package com.example.fleamarket.servlet;

import com.example.fleamarket.dao.ItemDAO;
import com.example.fleamarket.entity.Item;
import com.example.fleamarket.entity.User;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/updateStatus")
public class UpdateStatusServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("currentUser");
        int itemId = Integer.parseInt(req.getParameter("id"));
        int status = Integer.parseInt(req.getParameter("status")); // 1:已售, 0:在售

        ItemDAO dao = new ItemDAO();
        Item item = dao.getItemById(itemId);

        // 权限检查：只有卖家自己能改状态
        if (user != null && item != null && user.getId() == item.getSellerId()) {
            dao.updateStatus(itemId, status);
        }
        resp.sendRedirect("profile");
    }
}