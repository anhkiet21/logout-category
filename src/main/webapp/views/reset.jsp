<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Đặt lại mật khẩu</title>
</head>
<body>
	<h2>Đặt lại mật khẩu</h2>

	<c:if test="${not empty error}">
		<p style="color: red;">${error}</p>
	</c:if>
	<c:if test="${not empty success}">
		<p style="color: green;">${success}</p>
	</c:if>

	<form action="${pageContext.request.contextPath}/reset" method="post">
		<label for="password">Mật khẩu mới:</label> <input type="password"
			id="password" name="password" required> <br>
		<br> <label for="confirm">Xác nhận mật khẩu:</label> <input
			type="password" id="confirm" name="confirm" required> <br>
		<br>
		<button type="submit">Cập nhật mật khẩu</button>
	</form>
	<a href=""${pageContext.request.contextPath}/login"></a>
</body>
</html>
