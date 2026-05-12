<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>SEARCH POST</title>
</head>
<body>

<h2>Tìm kiếm bài viết</h2>

<form action="${pageContext.request.contextPath}/search" method="get">
    <input type="text" name="keyword" value="${keyword}" placeholder="nhập từ khóa" />
    <button type="submit">Tìm Kiếm</button>
</form>

<hr>

<!-- Nếu có keyword -->
<c:if test="${not empty keyword}">
    <p>Kết quả cho: <b>${keyword}</b></p>
</c:if>

<!-- Nếu có dữ liệu -->
<c:if test="${not empty posts}">
    <c:forEach var="post" items="${posts}">
        <div style="margin-bottom: 15px;">
            <h3>${post.title}</h3>
            <p>${post.body}</p>
        </div>
    </c:forEach>
</c:if>

<!-- Nếu không có kết quả -->
<c:if test="${empty posts and not empty keyword}">
    <p>Không tìm thấy kết quả</p>
</c:if>

</body>
</html>