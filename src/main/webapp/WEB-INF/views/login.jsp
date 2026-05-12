<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Đăng Nhập</title>
<style>
body {
	font-family: Arial, sans-serif;
	background-color: #f2f2f2;
	display: flex;
	justify-content: center;
	align-items: center;
	height: 100vh;
	margin: 0;
}

.login-box {
	background: white;
	padding: 30px;
	width: 350px;
	border-radius: 10px;
	box-shadow: 0 0 10px rgba(0, 0, 0, 0.1);
}

h2 {
	text-align: center;
	margin-bottom: 20px;
}

input {
	width: 100%;
	padding: 10px;
	margin-top: 5px;
	margin-bottom: 15px;
	border: 1px solid #ccc;
	border-radius: 5px;
	box-sizing: border-box;
}

button {
	width: 100%;
	padding: 10px;
	background-color: #007bff;
	color: white;
	border: none;
	border-radius: 5px;
	cursor: pointer;
	font-size: 16px;
}

button:hover {
	background-color: #0056b3;
}

.error {
	color: red;
	text-align: center;
	margin-bottom: 15px;
}
</style>

</head>
<body>
	<div class="login-box">

		<h2>Login</h2>

		<c:if test="${not empty mess}">
			<p class="error">${mess}</p>
		</c:if>

		<form action="${pageContext.request.contextPath}/login" method="post">

			UserName: <input name="userName" type="text"
				placeholder="Enter username"> Password: <input
				name="password" type="password" placeholder="Enter password">

			<button type="submit">Login</button>

		</form>

	</div>

</body>
</html>