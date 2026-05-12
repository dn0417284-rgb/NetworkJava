<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>SEARCH POST</title>

<style>
body {
	font-family: Arial, sans-serif;
	background-color: #f2f2f2;
	margin: 0;
	padding: 30px;
}

.container {
	width: 70%;
	margin: auto;
	background: white;
	padding: 25px;
	border-radius: 10px;
	box-shadow: 0 0 10px rgba(0, 0, 0, 0.1);
}

h2 {
	text-align: center;
	color: #333;
	margin-bottom: 20px;
}

form {
	display: flex;
	gap: 10px;
	margin-bottom: 20px;
}

input[type="text"] {
	flex: 1;
	padding: 10px;
	border: 1px solid #ccc;
	border-radius: 5px;
	font-size: 15px;
}

button {
	padding: 10px 20px;
	border: none;
	background-color: #007bff;
	color: white;
	border-radius: 5px;
	cursor: pointer;
	font-size: 15px;
}

button:hover {
	background-color: #0056b3;
}

.result-text {
	margin-bottom: 20px;
	color: #444;
}

.post {
	background-color: #fafafa;
	border-left: 5px solid #007bff;
	padding: 15px;
	margin-bottom: 15px;
	border-radius: 5px;
}

.post h3 {
	margin-top: 0;
	color: #007bff;
}

.post p {
	color: #555;
	line-height: 1.6;
}

.not-found {
	text-align: center;
	color: red;
	font-weight: bold;
}
</style>

</head>

<body>


	<div class="container">

		<h2>Tìm kiếm bài viết</h2>

		<form action="${pageContext.request.contextPath}/search" method="get">

			<input type="text" name="keyword" value="${keyword}"
				placeholder="Nhập từ khóa..." />

			<button type="submit">Tìm Kiếm</button>

		</form>

		<hr>

		<!-- Nếu có keyword -->
		<c:if test="${not empty keyword}">

			<p class="result-text">

				Kết quả cho: <b>${keyword}</b>

			</p>

		</c:if>

		<!-- Nếu có dữ liệu -->
		<c:if test="${not empty posts}">

			<c:forEach var="post" items="${posts}">

				<div class="post">

					<h3>${post.title}</h3>

					<p>${post.body}</p>

				</div>

			</c:forEach>

		</c:if>

		<!-- Nếu không có kết quả -->
		<c:if test="${empty posts and not empty keyword}">

			<p class="not-found">Không tìm thấy kết quả</p>

		</c:if>

	</div>



</body>
</html>