package com.example.fleamarket.servlet;

import com.example.fleamarket.dao.ItemDAO;
import com.example.fleamarket.entity.Item;
import com.example.fleamarket.entity.User;
import com.example.fleamarket.util.PathUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.UUID;

@WebServlet("/updateItem")
@MultipartConfig
public class UpdateItemServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        User currentUser = (User) req.getSession().getAttribute("currentUser");

        try {
            int itemId = Integer.parseInt(req.getParameter("id"));

            // 二次权限检查
            ItemDAO dao = new ItemDAO();
            Item oldItem = dao.getItemById(itemId);
            if (currentUser == null || oldItem.getSellerId() != currentUser.getId()) {
                resp.sendRedirect(req.getContextPath() + "/");
                return;
            }

            // 获取表单数据
            String name = req.getParameter("name");
            String priceStr = req.getParameter("price");
            String desc = req.getParameter("description");
            String category = req.getParameter("category");
            // 处理图片 (如果用户选了新图)
            Part filePart = req.getPart("file");
            String finalUrl = null; // 默认为空，表示不修改图片

            if (filePart != null && filePart.getSize() > 0) {
                // 有新图片上传，逻辑和发布时一样
                String fileName = filePart.getSubmittedFileName();
                String suffix = fileName.substring(fileName.lastIndexOf("."));
                String newFileName = UUID.randomUUID().toString() + suffix;

                File uploadDir = PathUtil.getImageDir(getServletContext());
                if (!uploadDir.exists()) uploadDir.mkdirs();

                java.nio.file.Path savePath = java.nio.file.Paths.get(uploadDir.getAbsolutePath(), newFileName);
                java.nio.file.Files.copy(filePart.getInputStream(), savePath, java.nio.file.StandardCopyOption.REPLACE_EXISTING);

                finalUrl = "image?name=" + newFileName;
            }

            // 更新对象
            Item item = new Item();
            item.setId(itemId);
            item.setName(name);
            item.setPrice(new BigDecimal(priceStr));
            item.setDescription(desc);
            item.setImageUrl(finalUrl); // 如果是 null，DAO 层会忽略更新这个字段
            item.setCategory(category);
            dao.updateItem(item);
            resp.sendRedirect(req.getContextPath() + "/");

        } catch (Exception e) {
            e.printStackTrace();
            resp.getWriter().write("Update Error: " + e.getMessage());
        }
    }
}