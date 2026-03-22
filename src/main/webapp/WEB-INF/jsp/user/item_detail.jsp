<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <title>${item.title} — Книжный магазин</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="container">
    <%@ include file="../common/header.jsp" %>
    <div class="item-detail">
        <h2>${item.title}</h2>
        <p><strong>Автор:</strong> ${item.author}</p>
        <p><strong>Жанр:</strong> ${item.genre}</p>
        <p><strong>Описание:</strong> ${item.description}</p>
        <p><strong>Цена:</strong> <fmt:formatNumber value="${item.price}" type="currency" currencySymbol="₽"/></p>
        <p><strong>В наличии:</strong> ${item.quantity} шт.</p>

        <c:if test="${not empty errorMessage}"><div class="error">${errorMessage}</div></c:if>

        <c:if test="${not empty sessionScope.user}">
            <c:if test="${item.quantity gt 0}">
                <form action="${pageContext.request.contextPath}/controller" method="post">
                    <input type="hidden" name="command" value="CREATE_ORDER"/>
                    <input type="hidden" name="itemId" value="${item.id}"/>
                    <div class="form-group">
                        <label>Количество:</label>
                        <input type="number" name="quantity" value="1" min="1" max="${item.quantity}" required/>
                    </div>
                    <button type="submit" class="btn">Заказать</button>
                </form>
            </c:if>
            <c:if test="${item.quantity eq 0}">
                <p class="error">Нет в наличии</p>
            </c:if>
        </c:if>
        <c:if test="${empty sessionScope.user}">
            <p><a href="${pageContext.request.contextPath}/controller?command=LOGIN">Войдите</a>, чтобы заказать.</p>
        </c:if>
        <a href="${pageContext.request.contextPath}/controller?command=SHOW_ITEMS" class="btn btn-secondary">← Назад</a>
    </div>
</div>
</body>
</html>
