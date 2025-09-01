<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Đặt lại mật khẩu</title>
</head>
<body>
	<h2>Đặt lại mật khẩu mới</h2>
	<c:if test="${not empty alert}">
		<p style="color: red;">${alert}</p>
	</c:if>

	<form action="${pageContext.request.contextPath}/forget" method="post">
		<label for="email">Email:</label> <input type="email" id="email"
			name="email" required> <br> <br>
		<button type="submit">Gửi OTP</button>
	</form>

</body>
</html>
