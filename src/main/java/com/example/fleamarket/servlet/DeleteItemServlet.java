package com.example.fleamarket.servlet;

import com.example.fleamarket.dao.ItemDAO;
import com.example.fleamarket.entity.Item;
import com.example.fleamarket.entity.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/deleteItem")
public class DeleteItemServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 1. 获取要删除的商品ID
        String idStr = req.getParameter("id");
        if (idStr == null) return;
        int itemId = Integer.parseInt(idStr);

        // 2. 安全检查：必须登录，且必须是该商品的发布者才能删除
        User currentUser = (User) req.getSession().getAttribute("currentUser");
        // ... 前面的代码不变 ...
        ItemDAO dao = new ItemDAO();
        Item item = dao.getItemById(itemId);

        // 修改判断逻辑：
        // 允许删除的条件：(登录了) 并且 (是这个商品的卖家 OR 是管理员)
        if (currentUser != null && item != null &&
                (item.getSellerId() == currentUser.getId() || currentUser.getRole() == 1)) {

            dao.deleteItem(itemId);
        }

        // 删完后，如果我是管理员，应该回到管理员后台；如果是普通用户，回首页
        if (currentUser != null && currentUser.getRole() == 1) {
            resp.sendRedirect("admin?action=items"); // 回到管理员商品管理页
        } else {
            resp.sendRedirect(req.getContextPath() + "/");
        }
    }
}