<%@ page contentType="text/html;charset=UTF-8" language="java" isErrorPage="true" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ru">
<head><meta charset="UTF-8"><title>Ошибка</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css"></head>
<body>
<div class="container">
    <h1>Произошла ошибка</h1>
    <div class="error">
        <c:choose>
            <c:when test="${not empty errorMessage}">${errorMessage}</c:when>
            <c:otherwise>Неизвестная ошибка. Попробуйте позже.</c:otherwise>
        </c:choose>
    </div>
    <a href="${pageContext.request.contextPath}/controller?command=SHOW_ITEMS" class="btn">На главную</a>
</div>
</body>
</html>
