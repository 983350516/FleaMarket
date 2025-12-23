<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
  <meta charset="UTF-8">
  <title>发布闲置 - 闲置鱼</title>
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
        <a href="./" class="header-link"><i class="fas fa-home mr-1"></i>回首页</a>
        <a href="profile" class="header-link"><i class="fas fa-user mr-1"></i>我的</a>
      </div>
    </div>
  </div>
</header>

<div class="container mt-4 mb-5">
  <div class="row justify-content-center">
    <div class="col-md-8">
      <div class="detail-container mt-0 p-4">
        <div class="text-center mb-4">
          <h3 class="font-weight-bold">✨ 发布宝贝</h3>
          <p class="text-muted">填写详细信息，能更快卖出哦</p>
        </div>

        <form action="publish" method="post" enctype="multipart/form-data">

          <div class="form-group">
            <label class="font-weight-bold">商品名称</label>
            <input type="text" name="name" class="form-control xy-input" placeholder="例如：99新 iPad Air 5 256G" required>
          </div>

          <div class="form-row">
            <div class="form-group col-md-6">
              <label class="font-weight-bold">价格 (元)</label>
              <div class="input-group">
                <div class="input-group-prepend">
                  <span class="input-group-text bg-light border-0">¥</span>
                </div>
                <input type="number" step="0.01" name="price" class="form-control xy-input" placeholder="0.00" required>
              </div>
            </div>
            <div class="form-group col-md-6">
              <label class="font-weight-bold">分类</label>
              <select name="category" class="form-control xy-input" style="height: 48px;">
                <option value="书籍教材">书籍教材</option>
                <option value="数码产品">数码产品</option>
                <option value="生活用品">生活用品</option>
                <option value="运动器材">运动器材</option>
                <option value="其他">其他</option>
              </select>
            </div>
          </div>

          <div class="form-group">
            <label class="font-weight-bold">商品描述</label>
            <textarea name="description" class="form-control xy-input" rows="5" style="height: auto; padding-top:15px;" placeholder="描述一下成色、入手渠道、转手原因..." required></textarea>
          </div>

          <div class="form-group">
            <label class="font-weight-bold d-block">上传实拍图</label>
            <div class="custom-file">
              <input type="file" name="file" class="custom-file-input" id="customFile" accept="image/*" required>
              <label class="custom-file-label xy-input pt-2" for="customFile" style="border:none; background:#f0f0f0;">选择图片...</label>
            </div>
            <small class="text-muted mt-2 d-block"><i class="fas fa-camera"></i> 请上传清晰的实拍图，首图将作为封面展示</small>
          </div>

          <hr class="my-4">

          <button type="submit" class="xy-btn-primary btn-lg btn-block">
            <i class="fas fa-check mr-2"></i>立即发布
          </button>
          <a href="./" class="btn btn-link btn-block text-muted">取消返回</a>
        </form>
      </div>
    </div>
  </div>
</div>

<script>
  document.querySelector('.custom-file-input').addEventListener('change', function(e){
    var fileName = document.getElementById("customFile").files[0].name;
    var nextSibling = e.target.nextElementSibling;
    nextSibling.innerText = fileName;
  })
</script>

</body>
</html>