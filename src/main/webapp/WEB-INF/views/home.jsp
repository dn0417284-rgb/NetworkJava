<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>NEW FEEDS</title>
<style>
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
	<!-- Nếu có dữ liệu -->
	<c:if test="${not empty list_post}">

		<c:forEach var="post" items="${list_post}">

			<div class="post">

				<h3>${post.title}</h3>

				<p>${post.body}</p>

			</div>

		</c:forEach>

	</c:if>

	<!-- Nếu không có kết quả -->
	<c:if test="${empty list_post}">

		<p class="not-found">Không có bài đăng mới</p>

	</c:if>
</body>
</html>