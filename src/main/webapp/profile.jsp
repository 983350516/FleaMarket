<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <title>我的闲置 - 闲置鱼</title>
    <meta name="referrer" content="no-referrer">
    <link rel="stylesheet" href="https://cdn.staticfile.org/twitter-bootstrap/4.6.1/css/bootstrap.min.css">
    <link rel="stylesheet" href="https://cdn.staticfile.org/font-awesome/5.15.4/css/all.min.css">
    <link rel="stylesheet" href="css/style.css">
</head>
<body class="bg-light">

<header class="xy-header sticky-top">
    <div class="container">
        <div class="d-flex align-items-center justify-content-between">
            <a href="./" class="xy-logo"><i class="fas fa-fish mr-1"></i>闲置鱼</a>
            <div class="d-flex align-items-center">
                <a href="./" class="header-link"><i class="fas fa-home mr-1"></i>回首页</a>
                <a href="logout" class="header-link text-danger"><i class="fas fa-sign-out-alt mr-1"></i>退出</a>
            </div>
        </div>
    </div>
</header>

<div class="container mt-4">
    <div class="row">
        <div class="col-md-3 mb-4">
            <div class="user-sidebar-card sticky-top" style="top: 80px;">
                <div class="user-avatar-large">
                    <i class="fas fa-user-circle text-warning"></i>
                </div>
                <h5 class="font-weight-bold mb-1">${sessionScope.currentUser.username}</h5>
                <p class="text-muted small mb-3">信用极好</p>

                <hr>

                <form action="updateProfile" method="post" class="text-left">
                    <div class="form-group">
                        <label class="small font-weight-bold text-muted">联系方式</label>
                        <input type="text" name="contact" class="form-control form-control-sm" value="${sessionScope.currentUser.contact}" required>
                    </div>
                    <div class="form-group">
                        <label class="small font-weight-bold text-muted">修改密码 (选填)</label>
                        <input type="password" name="password" class="form-control form-control-sm" placeholder="留空则不改">
                    </div>
                    <button type="submit" class="btn btn-warning btn-sm btn-block font-weight-bold">保存修改</button>
                </form>

                <hr>
                <a href="publish.jsp" class="btn btn-outline-dark btn-sm btn-block">
                    <i class="fas fa-plus mr-1"></i>发布新宝贝
                </a>
            </div>
        </div>

        <div class="col-md-9">
            <h4 class="font-weight-bold mb-3 pl-2 border-left border-warning" style="border-width: 4px !important;">
                我发布的宝贝 <small class="text-muted ml-2" style="font-size: 0.9rem">共 ${myItems.size()} 件</small>
            </h4>

            <c:if test="${empty myItems}">
                <div class="text-center py-5 text-muted">
                    <i class="fas fa-box-open fa-3x mb-3 text-secondary"></i>
                    <p>你的橱窗是空的，快去发布闲置吧！</p>
                    <a href="publish.jsp" class="btn btn-warning">去发布</a>
                </div>
            </c:if>

            <div class="row">
                <c:forEach items="${myItems}" var="item">
                    <div class="col-md-4 col-sm-6">
                        <div class="xy-card">
                            <div class="xy-card-img-wrapper">
                                <img src="${item.imageUrl}" class="xy-card-img" alt="${item.name}">
                                <c:if test="${item.status == 1}">
                                    <div style="position:absolute; top:0; left:0; width:100%; height:100%; background:rgba(0,0,0,0.5); display:flex; align-items:center; justify-content:center; color:white; font-weight:bold; font-size:1.5rem;">
                                        已售出
                                    </div>
                                </c:if>
                            </div>

                            <div class="xy-card-body">
                                <div class="xy-title">${item.name}</div>
                                <div class="d-flex justify-content-between align-items-center mb-2">
                                    <div class="xy-price"><span>¥</span>${item.price}</div>
                                    <small class="text-muted">${item.category}</small>
                                </div>

                                <div class="btn-group w-100 btn-group-sm">
                                    <c:if test="${item.status == 0}">
                                        <a href="updateStatus?id=${item.id}&status=1" class="btn btn-outline-success">标记已售</a>
                                    </c:if>
                                    <c:if test="${item.status == 1}">
                                        <a href="updateStatus?id=${item.id}&status=0" class="btn btn-outline-secondary">重新上架</a>
                                    </c:if>
                                    <a href="editItem?id=${item.id}" class="btn btn-outline-info">编辑</a>
                                    <a href="deleteItem?id=${item.id}" class="btn btn-outline-danger" onclick="return confirm('确定删除吗？')">删除</a>
                                </div>
                            </div>
                        </div>
                    </div>
                </c:forEach>
            </div>
        </div>
    </div>
</div>

<script>
    const urlParams = new URLSearchParams(window.location.search);
    if (urlParams.get('msg') === 'success') {
        alert('个人资料修改成功！');
    }
</script>

</body>
</html>