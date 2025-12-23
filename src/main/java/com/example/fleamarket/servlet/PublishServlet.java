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

@WebServlet("/publish")
@MultipartConfig // 核心注解：必须加这个才能接收上传的文件
public class PublishServlet extends HttpServlet {

    // 图片存储的物理路径（对应你第一步创建的文件夹）
    private static final String UPLOAD_DIR = "D:/flea_images";

    // ... 前面的包导入保持不变，注意引入 com.example.util.PathUtil ...

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // ... 前面的代码（获取文本参数）保持不变 ...
        req.setCharacterEncoding("UTF-8");
        User currentUser = (User) req.getSession().getAttribute("currentUser");
        // ... 检查登录代码 ...

        try {
            // 获取文本参数
            String name = req.getParameter("name");
            String priceStr = req.getParameter("price");
            String desc = req.getParameter("description");
            String category = req.getParameter("category");
            // --- 修改开始 ---

            // 3. 处理文件上传
            Part filePart = req.getPart("file");
            String fileName = filePart.getSubmittedFileName();
            String suffix = fileName.substring(fileName.lastIndexOf("."));
            String newFileName = java.util.UUID.randomUUID().toString() + suffix;

            // 3.3 【关键】动态获取文件夹位置
            File uploadDir = PathUtil.getImageDir(getServletContext());
            // 如果文件夹不存在（虽然 PathUtil 会找，但以防万一），尝试创建
            if (!uploadDir.exists()) uploadDir.mkdirs();

            System.out.println("图片将保存到: " + uploadDir.getAbsolutePath()); // 可以在控制台看到路径

            // 3.4 写入文件
            java.nio.file.Path savePath = java.nio.file.Paths.get(uploadDir.getAbsolutePath(), newFileName);
            java.nio.file.Files.copy(filePart.getInputStream(), savePath, java.nio.file.StandardCopyOption.REPLACE_EXISTING);

            // 4. 【关键】生成访问 URL
            // 现在我们通过 ImageServlet 访问，格式改为： image?name=文件名
            String finalUrl = "image?name=" + newFileName;

            // --- 修改结束，后面的代码保持不变 ---

            Item item = new Item();
            item.setName(name);
            item.setPrice(new BigDecimal(priceStr));
            item.setDescription(desc);
            item.setImageUrl(finalUrl);
            item.setSellerId(currentUser.getId());
            item.setCategory(category);
            ItemDAO dao = new ItemDAO();
            if (dao.addItem(item)) {
                resp.sendRedirect(req.getContextPath() + "/");
            } else {
                resp.getWriter().write("Database Error");
            }

        } catch (Exception e) {
            e.printStackTrace();
            resp.getWriter().write("Error: " + e.getMessage());
        }
    }
}