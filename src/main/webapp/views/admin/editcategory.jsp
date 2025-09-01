<%@ page contentType="text/html; charset=UTF-8" language="java"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Edit Category</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background: #f9f9f9;
            margin: 0;
            padding: 0;
        }
        .container {
            width: 600px;
            margin: 40px auto;
            background: #fff;
            padding: 25px 30px;
            border-radius: 8px;
            box-shadow: 0 4px 10px rgba(0,0,0,0.1);
        }
        h2 {
            text-align: center;
            margin-bottom: 25px;
            color: #333;
        }
        .form-group {
            margin-bottom: 18px;
        }
        label {
            font-weight: bold;
            display: block;
            margin-bottom: 6px;
            color: #444;
        }
        input[type="text"],
        input[type="file"] {
            width: 100%;
            padding: 10px;
            border: 1px solid #ddd;
            border-radius: 5px;
            box-sizing: border-box;
        }
        input[type="file"] {
            padding: 5px;
        }
        .img-thumbnail {
            border: 1px solid #ddd;
            border-radius: 6px;
            margin-top: 5px;
        }
        .btn {
            display: inline-block;
            padding: 10px 16px;
            border: none;
            border-radius: 5px;
            margin-top: 10px;
            cursor: pointer;
            font-size: 14px;
            text-decoration: none;
        }
        .btn-success {
            background-color: #28a745;
            color: #fff;
        }
        .btn-success:hover {
            background-color: #218838;
        }
        .btn-secondary {
            background-color: #6c757d;
            color: #fff;
        }
        .btn-secondary:hover {
            background-color: #5a6268;
        }
        .btn-warning {
            background-color: #ffc107;
            color: #000;
        }
        .btn-warning:hover {
            background-color: #e0a800;
        }
        .button-group {
            margin-top: 15px;
            text-align: center;
        }
    </style>
</head>
<body>
<div class="container">
    <h2>Chỉnh sửa danh mục</h2>

    <c:url value="/admin/category/edit" var="editUrl"/>
    <form role="form" action="${editUrl}" method="post" enctype="multipart/form-data">


        <input type="hidden" name="cateid" value="${category.cateid}" />

        <div class="form-group">
            <label for="name">Tên danh mục:</label>
            <input type="text" id="catename" name="catename"
                   value="${category.catename}" required />
        </div>


        <div class="form-group">
            <label>Ảnh đại diện hiện tại:</label>
            <c:url value="/image?fname=${category.icon}" var="imgUrl"/>
            <br>
            <img class="img-thumbnail" width="150" src="${imgUrl}" alt="Category Icon">

            <label for="icon" style="margin-top:10px;">Chọn ảnh mới:</label>
            <input type="file" id="icon" name="icon" accept="image/*" />
        </div>

        <!-- Nút -->
        <div class="button-group">
            <button type="submit" class="btn btn-success">Cập nhật</button>
            <button type="reset" class="btn btn-secondary">Reset</button>
            <a href="<c:url value='/admin/category/list' />" class="btn btn-warning">Quay lại</a>
        </div>
    </form>
</div>
</body>
</html>
