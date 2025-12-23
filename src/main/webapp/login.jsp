<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <title>登录 - 闲置鱼</title>
    <link rel="stylesheet" href="https://cdn.staticfile.org/twitter-bootstrap/4.6.1/css/bootstrap.min.css">
    <link rel="stylesheet" href="https://cdn.staticfile.org/font-awesome/5.15.4/css/all.min.css">
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

<div class="container pt-4">
    <a href="./" class="xy-logo"><i class="fas fa-fish mr-1"></i>闲置鱼</a>
</div>

<div class="auth-wrapper">
    <div class="auth-card">
        <div class="text-center mb-4">
            <h2 class="auth-title">欢迎回来</h2>
            <p class="text-muted">登录账号，继续你的闲置之旅</p>
        </div>

        <p class="text-danger text-center font-weight-bold">${error}</p>
        <c:if test="${param.msg == 'reg_success'}">
            <div class="alert alert-success text-center">注册成功，请登录</div>
        </c:if>

        <form action="login" method="post">
            <div class="form-group">
                <label class="font-weight-bold">账号</label>
                <input type="text" name="username" class="form-control xy-input" placeholder="请输入用户名" required>
            </div>
            <div class="form-group">
                <label class="font-weight-bold">密码</label>
                <input type="password" name="password" class="form-control xy-input" placeholder="请输入密码" required>
            </div>

            <button type="submit" class="xy-btn-primary mt-4">立即登录</button>
        </form>

        <div class="text-center mt-4">
            <span class="text-muted">还没有账号？</span>
            <a href="register.jsp" class="font-weight-bold text-dark" style="text-decoration: underline;">免费注册</a>
        </div>
    </div>
</div>

</body>
</html>