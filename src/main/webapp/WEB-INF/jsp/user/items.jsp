<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <title>Книги — Книжный магазин</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="container">
    <%@ include file="../common/header.jsp" %>
    <h2>Каталог книг</h2>
    <c:if test="${not empty errorMessage}"><div class="error">${errorMessage}</div></c:if>
    <c:if test="${not empty successMessage}"><div class="success">${successMessage}</div></c:if>
    <div class="items-grid">
        <c:forEach var="item" items="${items}">
            <div class="item-card">
                <h3>${item.title}</h3>
                <p class="author">${item.author}</p>
                <p class="genre">${item.genre}</p>
                <p class="price"><fmt:formatNumber value="${item.price}" type="currency" currencySymbol="$"/></p>
                <p class="stock">В наличии: ${item.quantity} шт.</p>
                <a href="${pageContext.request.contextPath}/controller?command=SHOW_ITEM_DETAIL&itemId=${item.id}"
                   class="btn btn-sm">Подробнее</a>
            </div>
        </c:forEach>
        <c:if test="${empty items}">
            <p>Книги недоступны.</p>
        </c:if>
    </div>
</div>
</body>
</html>