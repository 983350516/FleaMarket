package com.example.fleamarket.servlet;


import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/logout")
public class LogoutServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 销毁 Session（收回通行证）
        req.getSession().invalidate();
        //以此回到首页
        resp.sendRedirect(req.getContextPath() + "/");
    }
}