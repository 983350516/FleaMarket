<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <title>注册 - 闲置鱼</title>
    <link rel="stylesheet" href="https://cdn.staticfile.org/twitter-bootstrap/4.6.1/css/bootstrap.min.css">
    <link rel="stylesheet" href="https://cdn.staticfile.org/font-awesome/5.15.4/css/all.min.css">
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

<div class="container pt-4">
    <a href="./" class="xy-logo"><i class="fas fa-fish mr-1"></i>闲置鱼</a>
</div>

<div class="auth-wrapper" style="min-height: 70vh;">
    <div class="auth-card">
        <div class="text-center mb-4">
            <h2 class="auth-title">加入闲置鱼</h2>
            <p class="text-muted">30秒完成注册，开启交易</p>
        </div>

        <p class="text-danger text-center">${error}</p>

        <form action="register" method="post">
            <div class="form-group">
                <label class="font-weight-bold">用户名</label>
                <input type="text" name="username" class="form-control xy-input" placeholder="取个好听的名字" required>
            </div>
            <div class="form-group">
                <label class="font-weight-bold">密码</label>
                <input type="password" name="password" class="form-control xy-input" placeholder="设置登录密码" required>
            </div>
            <div class="form-group">
                <label class="font-weight-bold">联系方式</label>
                <input type="text" name="contact" class="form-control xy-input" placeholder="QQ / 微信 / 手机号" required>
            </div>

            <button type="submit" class="xy-btn-primary mt-4">注册并登录</button>
        </form>

        <div class="text-center mt-4">
            <span class="text-muted">已有账号？</span>
            <a href="login.jsp" class="font-weight-bold text-dark" style="text-decoration: underline;">直接登录</a>
        </div>
    </div>
</div>

</body>
</html>