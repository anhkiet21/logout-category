<%@ page contentType="text/html; charset=UTF-8" language="java"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Danh sách danh mục</title>
<style>
table {
	border-collapse: collapse;
	width: 80%;
	margin: 20px auto;
}

th, td {
	border: 1px solid #ccc;
	padding: 8px 12px;
	text-align: center;
}

th {
	background-color: #f2f2f2;
}

img {
	border: 1px solid #ddd;
	border-radius: 4px;
}
</style>
</head>
<body>
	<h2 style="text-align: center;">Danh sách danh mục</h2>

	<table>
		<tr>
			<th>STT</th>
			<th>Ảnh đại diện</th>
			<th>Tên danh mục</th>
			<th>Hành động</th>
		</tr>
		<c:forEach items="${cateList}" var="cate" varStatus="stt">
			<tr>
				<td>${stt.index + 1}</td>
				<td><c:url value="/image" var="imgUrl">
						<c:param name="fname" value="${cate.icon}" />
					</c:url> <img src="${imgUrl}" height="100" width="120" alt="icon" /></td>
				<td>${cate.catename}</td>
				<td><c:url value="/admin/category/edit" var="editUrl">
						<c:param name="id" value="${cate.cateid}" />
					</c:url> <c:url value="/admin/category/delete" var="deleteUrl">
						<c:param name="id" value="${cate.cateid}" />
					</c:url> <a href="${editUrl}">Sửa</a> | <a href="${deleteUrl}"
					onclick="return confirm('Bạn có chắc muốn xóa?')">Xóa</a></td>
			</tr>
		</c:forEach>
	</table>

	<div style="text-align: center; margin-top: 20px;">
		<a href="${pageContext.request.contextPath}/admin/category/add">➕
			Thêm danh mục mới</a>
	</div>
</body>
</html>
