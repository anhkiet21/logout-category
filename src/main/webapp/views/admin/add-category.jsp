<%@ page contentType="text/html; charset=UTF-8" language="java"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Thêm danh mục</title>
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
	box-shadow: 0 4px 10px rgba(0, 0, 0, 0.1);
}

h2 {
	text-align: center;
	margin-bottom: 25px;
	color: #333;
}

.form-group, .mb-3 {
	margin-bottom: 18px;
}

label {
	font-weight: bold;
	display: block;
	margin-bottom: 6px;
	color: #444;
}

input[type="text"], input[type="file"] {
	width: 100%;
	padding: 10px;
	border: 1px solid #ddd;
	border-radius: 5px;
	box-sizing: border-box;
}

input[type="file"] {
	padding: 5px;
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

.button-group {
	margin-top: 15px;
	text-align: center;
}
</style>
</head>
<body>
	<div class="container">
		<h2>Thêm danh mục</h2>

		<form action="${pageContext.request.contextPath}/admin/category/add"
			method="post" enctype="multipart/form-data">

			<!-- Tên danh mục -->
			<div class="form-group">
				<label for="name">Tên danh mục:</label> <input type="text" id="name"
					name="name" placeholder="Nhập tên danh mục" required>
			</div>

			<!-- Ảnh -->
			<div class="form-group">
				<label for="icon">Ảnh đại diện:</label> <input type="file" id="icon"
					name="icon" accept="image/*">
			</div>

			<!-- Nút -->
			<div class="button-group">
				<button type="submit" class="btn btn-success">Thêm</button>
				<button type="button" class="btn btn-secondary"
					onclick="window.location.href='${pageContext.request.contextPath}/admin/category/list'">
					Hủy</button>
			</div>

		</form>
	</div>
</body>
</html>
