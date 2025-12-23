package com.example.fleamarket.servlet;

import com.example.fleamarket.dao.UserDAO;
import com.example.fleamarket.entity.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/updateProfile")
public class UpdateProfileServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        User currentUser = (User) req.getSession().getAttribute("currentUser");
        if (currentUser == null) {
            resp.sendRedirect("login.jsp");
            return;
        }

        // 1. 获取表单数据
        String contact = req.getParameter("contact");
        String password = req.getParameter("password");

        // 2. 更新 Session 中的对象
        currentUser.setContact(contact);
        // 如果用户填写了新密码，就更新；留空则不改
        if (password != null && !password.trim().isEmpty()) {
            currentUser.setPassword(password);
        }

        // 3. 更新数据库
        UserDAO dao = new UserDAO();
        boolean success = dao.updateUser(currentUser);

        // 4. 返回个人主页
        if (success) {
            // 更新 Session (虽然上面 set 了，但为了保险起见重新 set 一次)
            req.getSession().setAttribute("currentUser", currentUser);
            // 带一个成功参数，方便前端弹窗提示
            resp.sendRedirect("profile?msg=success");
        } else {
            resp.getWriter().write("Update Failed");
        }
    }
}