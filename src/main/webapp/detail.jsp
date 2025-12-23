<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <title>${item.name} - 详情</title>
    <meta name="referrer" content="no-referrer">
    <link rel="stylesheet" href="https://cdn.staticfile.org/twitter-bootstrap/4.6.1/css/bootstrap.min.css">
    <link rel="stylesheet" href="https://cdn.staticfile.org/font-awesome/5.15.4/css/all.min.css">
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

<header class="xy-header">
    <div class="container">
        <div class="d-flex align-items-center justify-content-between">
            <a href="./" class="xy-logo"><i class="fas fa-fish mr-1"></i>闲置鱼</a>
            <div class="d-flex align-items-center">
                <a href="./" class="header-link"><i class="fas fa-home mr-1"></i>回首页</a>
                <c:if test="${not empty sessionScope.currentUser}">
                    <a href="profile" class="header-link"><i class="fas fa-user mr-1"></i>我的</a>
                </c:if>
            </div>
        </div>
    </div>
</header>

<div class="container pb-5">
    <nav aria-label="breadcrumb" class="mt-3">
        <ol class="breadcrumb bg-transparent pl-0 mb-0">
            <li class="breadcrumb-item"><a href="./" class="text-muted">首页</a></li>
            <li class="breadcrumb-item"><a href="./?category=${item.category}" class="text-muted">${item.category}</a></li>
            <li class="breadcrumb-item active" aria-current="page">商品详情</li>
        </ol>
    </nav>

    <div class="detail-container">
        <div class="row">
            <div class="col-md-7">
                <div class="detail-img-box text-center">
                    <img src="${item.imageUrl}" class="detail-img" alt="${item.name}">
                </div>
            </div>

            <div class="col-md-5 mt-4 mt-md-0 d-flex flex-column justify-content-between">
                <div>
                    <div class="d-flex align-items-center mb-2">
                        <span class="badge badge-warning text-white mr-2" style="font-size: 0.9rem;">${item.category}</span>
                        <c:if test="${item.status == 0}"><span class="badge badge-success">交易中</span></c:if>
                        <c:if test="${item.status == 1}"><span class="badge badge-secondary">已卖出</span></c:if>
                    </div>

                    <h2 class="font-weight-bold mb-3" style="line-height: 1.4;">${item.name}</h2>
                    <div class="detail-price">¥ ${item.price}</div>

                    <div class="bg-light p-3 rounded mb-4" style="color: #555; line-height: 1.6;">
                        <i class="fas fa-quote-left text-muted mr-2"></i>
                        ${item.description}
                    </div>

                    <div class="seller-card-mini">
                        <div class="mr-3">
                            <i class="fas fa-user-circle fa-3x text-warning"></i>
                        </div>
                        <div>
                            <div class="font-weight-bold">${seller.username}</div>
                            <div class="text-muted small">发布于 ${item.publishTime}</div>
                            <div class="text-muted small">信用极好 · 实名认证</div>
                        </div>
                    </div>
                </div>

                <div>
                    <c:if test="${not empty sessionScope.currentUser}">
                        <c:choose>
                            <c:when test="${sessionScope.currentUser.id == item.sellerId}">
                                <div class="alert alert-warning text-center small mb-2">
                                    <i class="fas fa-info-circle mr-1"></i>这是你发布的宝贝
                                </div>
                                <a href="profile" class="xy-btn-primary btn-block text-center text-decoration-none">
                                    <i class="fas fa-cog mr-2"></i>管理我的宝贝
                                </a>
                            </c:when>

                            <c:otherwise>
                                <button class="btn btn-light btn-block font-weight-bold mb-2 text-left pl-3" disabled style="background:#e9ecef; border:none;">
                                    <i class="fab fa-weixin text-success mr-2"></i>联系方式：${seller.contact}
                                </button>
                                <a href="sellerProfile?id=${seller.id}" class="xy-btn-primary btn-block text-center text-decoration-none">
                                    <i class="fas fa-home mr-2"></i>访问卖家主页
                                </a>
                            </c:otherwise>
                        </c:choose>
                    </c:if>

                    <c:if test="${empty sessionScope.currentUser}">
                        <a href="login.jsp" class="xy-btn-primary btn-block text-center text-decoration-none">
                            <i class="fas fa-lock mr-2"></i>登录后查看联系方式
                        </a>
                    </c:if>
                </div>
            </div>
        </div>
    </div>
</div>

</body>
</html>