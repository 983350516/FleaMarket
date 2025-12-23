package com.example.fleamarket.util;

import javax.servlet.ServletContext;
import java.io.File;

public class PathUtil {

    // 自动寻找 flea_images 文件夹
    public static File getImageDir(ServletContext context) {
        // 1. 获取当前 Web 应用在硬盘上的真实路径 (通常在 out/artifacts/... 目录下)
        String webRoot = context.getRealPath("/");
        File current = new File(webRoot);

        // 2. 向上查找，最多找 10 层 (防止死循环)
        // 只要发现某一级目录下有一个叫 "flea_images" 的文件夹，就锁定它
        for (int i = 0; i < 10; i++) {
            if (current == null) break;

            File target = new File(current, "flea_images");
            if (target.exists() && target.isDirectory()) {
                return target; // 找到了！返回这个文件夹
            }

            current = current.getParentFile(); // 没找到，往上一级找
        }

        // 3. 如果实在找不到（比如刚解压还没建文件夹），就暂时存在 Web 根目录下，防止报错
        // 这样至少代码不会崩
        return new File(webRoot, "uploads_fallback");
    }
}