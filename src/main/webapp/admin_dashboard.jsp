<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <title>后台管理 - 闲置鱼</title>
    <meta name="referrer" content="no-referrer">
    <link rel="stylesheet" href="https://cdn.staticfile.org/twitter-bootstrap/4.6.1/css/bootstrap.min.css">
    <link rel="stylesheet" href="https://cdn.staticfile.org/font-awesome/5.15.4/css/all.min.css">
    <link rel="stylesheet" href="css/style.css">
</head>
<body class="bg-light">

<nav class="navbar navbar-dark bg-dark mb-4 shadow">
    <div class="container">
        <span class="navbar-brand font-weight-bold"><i class="fas fa-shield-alt mr-2"></i>闲置鱼 · 管理控制台</span>
        <div>
            <span class="text-light mr-3 small">管理员: ${sessionScope.currentUser.username}</span>
            <a href="./" class="btn btn-outline-light btn-sm mr-2">前台首页</a>
            <a href="logout" class="btn btn-danger btn-sm">退出</a>
        </div>
    </div>
</nav>

<div class="container">
    <c:if test="${param.msg == 'reset_ok'}">
        <div class="alert alert-success shadow-sm">密码已重置为 123456</div>
    </c:if>
    <c:if test="${param.msg == 'del_ok'}">
        <div class="alert alert-success shadow-sm">用户删除成功</div>
    </c:if>

    <div class="row mb-4">
        <div class="col-md-6">
            <div class="dashboard-stat-card">
                <h3 class="font-weight-bold">${userList != null ? userList.size() : '-'}</h3>
                <div class="text-muted">注册用户数</div>
            </div>
        </div>
        <div class="col-md-6">
            <div class="dashboard-stat-card" style="border-left-color: #28a745;">
                <h3 class="font-weight-bold">${itemList != null ? itemList.size() : '-'}</h3>
                <div class="text-muted">商品总数</div>
            </div>
        </div>
    </div>

    <ul class="nav nav-pills mb-3" id="pills-tab" role="tablist">
        <li class="nav-item">
            <a class="nav-link ${requestScope.viewType == 'users' ? 'active bg-warning text-dark font-weight-bold' : 'text-dark bg-white shadow-sm mr-2'}" href="admin?action=users">
                <i class="fas fa-users mr-1"></i>用户管理
            </a>
        </li>
        <li class="nav-item">
            <a class="nav-link ${requestScope.viewType == 'items' ? 'active bg-warning text-dark font-weight-bold' : 'text-dark bg-white shadow-sm'}" href="admin?action=items">
                <i class="fas fa-box mr-1"></i>商品管理
            </a>
        </li>
    </ul>

    <div class="xy-table mb-5">

        <c:if test="${requestScope.viewType == 'users'}">
            <table class="table table-hover mb-0">
                <thead>
                <tr>
                    <th class="pl-4">ID</th><th>用户名</th><th>联系方式</th><th class="text-right pr-4">操作</th>
                </tr>
                </thead>
                <tbody>
                <c:forEach items="${userList}" var="u">
                    <tr>
                        <td class="pl-4 text-muted">#${u.id}</td>
                        <td class="font-weight-bold">${u.username}</td>
                        <td>${u.contact}</td>
                        <td class="text-right pr-4">
                            <a href="admin?action=resetPwd&id=${u.id}" class="btn btn-sm btn-outline-warning mr-1" onclick="return confirm('确定重置密码吗？')">重置密码</a>
                            <a href="admin?action=deleteUser&id=${u.id}" class="btn btn-sm btn-outline-danger" onclick="return confirm('警告：删除用户会连同他的商品一起删除！')">删除</a>
                        </td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
        </c:if>

        <c:if test="${requestScope.viewType == 'items'}">
            <table class="table table-hover mb-0">
                <thead>
                <tr>
                    <th class="pl-4">图片</th><th>商品信息</th><th>卖家</th><th>状态</th><th class="text-right pr-4">操作</th>
                </tr>
                </thead>
                <tbody>
                <c:forEach items="${itemList}" var="item">
                    <tr>
                        <td class="pl-4">
                            <img src="${item.imageUrl}" class="rounded border" style="width: 50px; height: 50px; object-fit: cover;">
                        </td>
                        <td>
                            <div class="font-weight-bold text-truncate" style="max-width: 200px;">${item.name}</div>
                            <div class="text-danger small font-weight-bold">¥ ${item.price}</div>
                        </td>
                        <td>${item.sellerName}</td>
                        <td>
                            <c:if test="${item.status==0}"><span class="badge badge-success">在售</span></c:if>
                            <c:if test="${item.status==1}"><span class="badge badge-secondary">已售</span></c:if>
                        </td>
                        <td class="text-right pr-4">
                            <a href="deleteItem?id=${item.id}" class="btn btn-sm btn-outline-danger" onclick="return confirm('确定强制删除该商品吗？')">
                                <i class="fas fa-trash-alt mr-1"></i>违规删除
                            </a>
                        </td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
        </c:if>
    </div>
</div>

</body>
</html>