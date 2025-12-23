<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
  <meta charset="UTF-8">
  <title>编辑商品 - 闲置鱼</title>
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
      <div class="d-flex align-items-center">
        <a href="profile" class="header-link"><i class="fas fa-arrow-left mr-1"></i>返回我的</a>
      </div>
    </div>
  </div>
</header>

<div class="container mt-4 mb-5">
  <div class="row justify-content-center">
    <div class="col-md-8">
      <div class="detail-container mt-0 p-4">
        <div class="text-center mb-4">
          <h3 class="font-weight-bold">✏️ 编辑宝贝信息</h3>
        </div>

        <form action="updateItem" method="post" enctype="multipart/form-data">
          <input type="hidden" name="id" value="${item.id}">

          <div class="form-group">
            <label class="font-weight-bold">商品名称</label>
            <input type="text" name="name" class="form-control xy-input" value="${item.name}" required>
          </div>

          <div class="form-row">
            <div class="form-group col-md-6">
              <label class="font-weight-bold">价格</label>
              <input type="number" step="0.01" name="price" class="form-control xy-input" value="${item.price}" required>
            </div>
            <div class="form-group col-md-6">
              <label class="font-weight-bold">分类</label>
              <select name="category" class="form-control xy-input" style="height: 48px;">
                <option value="书籍教材" ${item.category == '书籍教材' ? 'selected' : ''}>书籍教材</option>
                <option value="数码产品" ${item.category == '数码产品' ? 'selected' : ''}>数码产品</option>
                <option value="生活用品" ${item.category == '生活用品' ? 'selected' : ''}>生活用品</option>
                <option value="运动器材" ${item.category == '运动器材' ? 'selected' : ''}>运动器材</option>
                <option value="其他" ${item.category == '其他' ? 'selected' : ''}>其他</option>
              </select>
            </div>
          </div>

          <div class="form-group">
            <label class="font-weight-bold">商品描述</label>
            <textarea name="description" class="form-control xy-input" rows="5" style="height: auto; padding-top:15px;" required>${item.description}</textarea>
          </div>

          <div class="form-group bg-light p-3 rounded">
            <label class="font-weight-bold d-block">商品图片</label>
            <div class="row align-items-center">
              <div class="col-auto">
                <div class="mb-2 text-muted small">当前图片:</div>
                <img src="${item.imageUrl}" class="rounded border" style="width: 80px; height: 80px; object-fit: cover;">
              </div>
              <div class="col">
                <div class="custom-file">
                  <input type="file" name="file" class="custom-file-input" id="editFile" accept="image/*">
                  <label class="custom-file-label xy-input pt-2" for="editFile" style="background:white;">更换图片 (可选)...</label>
                </div>
              </div>
            </div>
          </div>

          <hr class="my-4">

          <button type="submit" class="xy-btn-primary btn-lg btn-block">保存修改</button>
          <a href="profile" class="btn btn-link btn-block text-muted">放弃修改</a>
        </form>
      </div>
    </div>
  </div>
</div>

<script>
  document.querySelector('.custom-file-input').addEventListener('change', function(e){
    var fileName = document.getElementById("editFile").files[0].name;
    var nextSibling = e.target.nextElementSibling;
    nextSibling.innerText = fileName;
  })
</script>

</body>
</html>