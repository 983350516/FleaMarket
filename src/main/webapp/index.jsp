<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <title>校园闲置 - 首页</title>
    <meta name="referrer" content="no-referrer">
    <link rel="stylesheet" href="https://cdn.staticfile.org/twitter-bootstrap/4.6.1/css/bootstrap.min.css">
    <link rel="stylesheet" href="https://cdn.staticfile.org/font-awesome/5.15.4/css/all.min.css">
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

<header class="xy-header sticky-top">
    <div class="container">
        <div class="row align-items-center">

            <div class="col-lg-3 col-md-3 d-flex align-items-center">
                <a href="./" class="xy-logo">
                    <i class="fas fa-fish mr-1"></i>闲置鱼
                </a>
            </div>

            <div class="col-lg-6 col-md-6">
                <form action="./" method="get">
                    <div class="xy-search-box">
                        <i class="fas fa-search text-muted ml-1 mr-2"></i>
                        <input type="text" name="keyword" class="xy-search-input" placeholder="搜一下，发现校园好物..." value="${currentKeyword}">
                        <input type="hidden" name="category" value="${currentCategory}">
                        <button type="submit" class="xy-search-btn">搜索</button>
                    </div>
                </form>

                <div class="mt-2 text-center" style="font-size: 0.8rem; color: #333;">
                    <span class="mr-2 font-weight-bold">热搜:</span>
                    <a href="./?keyword=自行车" class="text-dark mr-3">自行车</a>
                    <a href="./?keyword=教材" class="text-dark mr-3">考研教材</a>
                    <a href="./?keyword=吉他" class="text-dark mr-3">吉他</a>
                    <a href="./?keyword=显示器" class="text-dark">显示器</a>
                </div>
            </div>

            <div class="col-lg-3 col-md-3 d-flex align-items-center justify-content-end">
                <c:if test="${empty sessionScope.currentUser}">
                    <a href="login.jsp" class="header-link"><i class="fas fa-user mr-1"></i>登录</a>
                    <a href="register.jsp" class="header-link">注册</a>
                </c:if>
                <c:if test="${not empty sessionScope.currentUser}">
                    <a href="publish.jsp" class="header-link">
                        <i class="fas fa-camera mr-1"></i>卖闲置
                    </a>

                    <div class="dropdown d-inline-block ml-3">
                        <a class="header-link dropdown-toggle" href="#" data-toggle="dropdown">
                            <span class="d-inline-block text-truncate" style="max-width: 100px; vertical-align: middle;">
                                    ${sessionScope.currentUser.username}
                            </span>
                        </a>
                        <div class="dropdown-menu dropdown-menu-right shadow border-0 mt-2">
                            <a class="dropdown-item" href="profile">我的闲置</a>
                            <c:if test="${sessionScope.currentUser.role == 1}">
                                <a class="dropdown-item" href="admin">后台管理</a>
                            </c:if>
                            <div class="dropdown-divider"></div>
                            <a class="dropdown-item text-danger" href="logout">退出登录</a>
                        </div>
                    </div>
                </c:if>
            </div>

        </div>
    </div>
</header>

<div class="category-bar border-bottom">
    <div class="container">
        <div class="d-flex align-items-center">
            <span class="mr-3 font-weight-bold text-dark"><i class="fas fa-th-large mr-1"></i>分类:</span>
            <a href="./" class="cat-pill ${empty currentCategory ? 'active' : ''}">猜你喜欢</a>
            <a href="./?category=书籍教材" class="cat-pill ${currentCategory == '书籍教材' ? 'active' : ''}">书籍教材</a>
            <a href="./?category=数码产品" class="cat-pill ${currentCategory == '数码产品' ? 'active' : ''}">数码产品</a>
            <a href="./?category=生活用品" class="cat-pill ${currentCategory == '生活用品' ? 'active' : ''}">生活用品</a>
            <a href="./?category=运动器材" class="cat-pill ${currentCategory == '运动器材' ? 'active' : ''}">运动器材</a>
            <a href="./?category=其他" class="cat-pill ${currentCategory == '其他' ? 'active' : ''}">其他宝贝</a>
        </div>
    </div>
</div>

<div class="container">
    <div class="row px-1"> <c:forEach items="${itemList}" var="item">
        <div class="col-xl-2 col-lg-3 col-md-4 col-sm-6 px-2"> <div class="xy-card" onclick="location.href='detail?id=${item.id}';" style="cursor: pointer;">
            <div class="xy-card-img-wrapper">
                <img src="${item.imageUrl}" class="xy-card-img" alt="${item.name}">
            </div>

            <div class="xy-card-body">
                <div class="xy-title">${item.name}</div>

                <div class="d-flex justify-content-between align-items-end">
                    <div class="xy-price"><span>¥</span>${item.price}</div>
                    <c:if test="${item.status == 1}">
                        <span class="badge badge-secondary" style="font-size: 0.6rem;">已出</span>
                    </c:if>
                </div>

                <div class="xy-meta">
                    <div>
                                <span class="d-inline-block text-truncate" style="max-width: 60px; vertical-align: middle;">
                                    <i class="fas fa-user-circle mr-1"></i>${item.sellerName}
                                </span>
                    </div>
                    <span class="text-muted" style="font-size: 0.6rem;">近期活跃</span>
                </div>
            </div>
        </div>
        </div>
    </c:forEach>
    </div>
</div>

<script src="https://cdn.staticfile.org/jquery/3.5.1/jquery.slim.min.js"></script>
<script src="https://cdn.staticfile.org/popper.js/1.16.1/umd/popper.min.js"></script>
<script src="https://cdn.staticfile.org/twitter-bootstrap/4.6.1/js/bootstrap.min.js"></script>

</body>
</html>