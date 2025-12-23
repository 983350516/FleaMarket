<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
  <meta charset="UTF-8">
  <title>${seller.username} 的闲置 - 闲置鱼</title>
  <meta name="referrer" content="no-referrer">
  <link rel="stylesheet" href="https://cdn.staticfile.org/twitter-bootstrap/4.6.1/css/bootstrap.min.css">
  <link rel="stylesheet" href="https://cdn.staticfile.org/font-awesome/5.15.4/css/all.min.css">
  <link rel="stylesheet" href="css/style.css">
</head>
<body class="bg-light">

<header class="xy-header">
  <div class="container">
    <div class="d-flex align-items-center justify-content-between">
      <a href="./" class="xy-logo"><i class="fas fa-fish mr-1"></i>闲置鱼</a>
      <a href="./" class="header-link"><i class="fas fa-home mr-1"></i>返回大厅</a>
    </div>
  </div>
</header>

<div style="background-color: var(--primary-yellow); padding: 40px 0; margin-bottom: 30px;">
  <div class="container text-center">
    <div style="width: 80px; height: 80px; background:white; border-radius:50%; margin:0 auto 15px; display:flex; align-items:center; justify-content:center;">
      <i class="fas fa-user text-dark fa-2x"></i>
    </div>
    <h2 class="font-weight-bold text-dark">${seller.username}</h2>
    <p class="text-dark mb-0"><i class="fab fa-weixin mr-1"></i>联系方式：${seller.contact}</p>
    <div class="mt-3">
      <span class="badge badge-light px-3 py-2 mr-2">实名认证</span>
      <span class="badge badge-light px-3 py-2">共发布 ${sellerItems.size()} 件宝贝</span>
    </div>
  </div>
</div>

<div class="container pb-5">
  <h4 class="font-weight-bold mb-4">Ta 的橱窗</h4>

  <div class="row">
    <c:forEach items="${sellerItems}" var="item">
      <div class="col-lg-3 col-md-4 col-sm-6">
        <div class="xy-card" onclick="location.href='detail?id=${item.id}';" style="cursor: pointer;">
          <div class="xy-card-img-wrapper">
            <img src="${item.imageUrl}" class="xy-card-img" alt="${item.name}">
            <c:if test="${item.status == 1}">
              <div style="position:absolute; top:0; left:0; width:100%; height:100%; background:rgba(0,0,0,0.5); display:flex; align-items:center; justify-content:center; color:white; font-weight:bold;">已出</div>
            </c:if>
          </div>
          <div class="xy-card-body">
            <div class="xy-title">${item.name}</div>
            <div class="d-flex justify-content-between align-items-center">
              <div class="xy-price"><span>¥</span>${item.price}</div>
            </div>
          </div>
        </div>
      </div>
    </c:forEach>
  </div>
</div>

</body>
</html>