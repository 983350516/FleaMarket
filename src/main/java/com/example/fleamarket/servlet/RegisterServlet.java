package com.example.fleamarket.servlet;


import com.example.fleamarket.dao.UserDAO;
import com.example.fleamarket.entity.User;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8"); // 防止中文乱码

        // 1. 获取表单数据
        String u = req.getParameter("username");
        String p = req.getParameter("password");
        String c = req.getParameter("contact"); // 联系方式

        // 2. 封装成 User 对象
        User user = new User(u, p, c, 0);

        // 3. 调用 DAO 存入数据库
        UserDAO dao = new UserDAO();
        boolean success = dao.register(user);

        if (success) {
            // 注册成功，跳转到登录页，并提示去登录
            resp.sendRedirect("login.jsp?msg=reg_success");
        } else {
            // 注册失败（通常是用户名已存在），回到注册页
            req.setAttribute("error", "注册失败，可能用户名已存在");
            req.getRequestDispatcher("register.jsp").forward(req, resp);
        }
    }
}