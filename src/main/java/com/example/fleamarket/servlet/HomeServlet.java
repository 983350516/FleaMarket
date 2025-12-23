package com.example.fleamarket.servlet;

import com.example.fleamarket.dao.ItemDAO;
import com.example.fleamarket.entity.Item;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

// urlPatterns = "" 表示这是网站的根路径（首页）
@WebServlet("")
public class HomeServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 1. 获取搜索关键词和分类参数
        req.setCharacterEncoding("UTF-8");
        String keyword = req.getParameter("keyword");
        String category = req.getParameter("category");

        // 2. 调用 DAO 的超级查询方法
        ItemDAO dao = new ItemDAO();
        List<Item> items = dao.searchItems(keyword, category);

        // 3. 回显参数 (为了让搜索框里保留刚才搜的字，分类选中刚才选的项)
        req.setAttribute("itemList", items);
        req.setAttribute("currentKeyword", keyword);
        req.setAttribute("currentCategory", category);

        req.getRequestDispatcher("index.jsp").forward(req, resp);
    }
}