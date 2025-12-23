package com.example.fleamarket.servlet;


import com.example.fleamarket.dao.UserDAO;
import com.example.fleamarket.entity.User;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");

        String u = req.getParameter("username");
        String p = req.getParameter("password");

        UserDAO dao = new UserDAO();
        User user = dao.login(u, p);

        if (user != null) {
            // 登录成功！
            req.getSession().setAttribute("currentUser", user);

            // --- 修改开始：区分跳转 ---
            if (user.getRole() == 1) {
                // 如果是管理员，去后台
                resp.sendRedirect("admin");
            } else {
                // 如果是普通用户，去首页
                resp.sendRedirect(req.getContextPath() + "/");
            }
        } else {
            // 登录失败
            req.setAttribute("error", "用户名或密码错误");
            req.getRequestDispatcher("login.jsp").forward(req, resp);
        }
    }
}