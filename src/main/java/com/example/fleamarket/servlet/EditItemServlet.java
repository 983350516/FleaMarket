package com.example.fleamarket.servlet;

import com.example.fleamarket.dao.ItemDAO;
import com.example.fleamarket.entity.Item;
import com.example.fleamarket.entity.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/editItem")
public class EditItemServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String idStr = req.getParameter("id");
        int itemId = Integer.parseInt(idStr);

        ItemDAO dao = new ItemDAO();
        Item item = dao.getItemById(itemId);

        // 权限检查
        User currentUser = (User) req.getSession().getAttribute("currentUser");
        if (currentUser == null || item == null || item.getSellerId() != currentUser.getId()) {
            resp.sendRedirect(req.getContextPath() + "/"); // 没权限，踢回首页
            return;
        }

        // 把查到的旧数据存进去，转发给 edit.jsp
        req.setAttribute("item", item);
        req.getRequestDispatcher("edit.jsp").forward(req, resp);
    }
}