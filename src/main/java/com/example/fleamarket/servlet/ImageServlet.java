package com.example.fleamarket.servlet;

import com.example.fleamarket.util.PathUtil;

import javax.servlet.ServletException;
import javax.servlet.ServletOutputStream;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.URLEncoder;

// 这个 Servlet 负责拦截所有以 /image 开头的请求
@WebServlet("/image")
public class ImageServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 1. 获取参数中的文件名，例如: http://.../image?name=xxxx.jpg
        String fileName = req.getParameter("name");

        if (fileName == null || fileName.isEmpty()) {
            resp.sendError(404);
            return;
        }

        // 2. 动态找到 storage 文件夹
        File imageDir = PathUtil.getImageDir(getServletContext());
        File file = new File(imageDir, fileName);

        // 3. 如果文件存在，就读取并返回
        if (file.exists()) {
            // 设置响应类型为图片
            String mimeType = getServletContext().getMimeType(fileName);
            if (mimeType == null) mimeType = "application/octet-stream";
            resp.setContentType(mimeType);

            // 读取文件并写入响应流
            try (FileInputStream in = new FileInputStream(file);
                 ServletOutputStream out = resp.getOutputStream()) {

                byte[] buffer = new byte[1024];
                int bytesRead;
                while ((bytesRead = in.read(buffer)) != -1) {
                    out.write(buffer, 0, bytesRead);
                }
            }
        } else {
            resp.sendError(404); // 图片不存在
        }
    }
}