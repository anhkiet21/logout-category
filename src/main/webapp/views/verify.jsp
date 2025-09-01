<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Xác minh OTP</title>
</head>
<body>
	<h2>Nhập mã OTP đã gửi tới email của bạn</h2>

	<c:if test="${not empty alert}">
		<p style="color: red;">${alert}</p>
	</c:if>
	<form action="${pageContext.request.contextPath}/verify" method="post">
		<label for="otp">Mã OTP:</label> <input type="text" id="otp"
			name="otp" required> <br> <br>
		<button type="submit">Xác minh</button>
	</form>

	<p>
		<a href="${pageContext.request.contextPath}/forget.jsp">Gửi lại
			OTP</a>
	</p>
</body>
</html>
