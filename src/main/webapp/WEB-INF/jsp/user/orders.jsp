<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <title>Мои заказы — Книжный магазин</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="container">
    <%@ include file="../common/header.jsp" %>
    <h2>Мои заказы</h2>
    <c:if test="${not empty successMessage}"><div class="success">${successMessage}</div></c:if>
    <c:choose>
        <c:when test="${not empty orders}">
            <table class="table">
                <thead>
                    <tr><th>#</th><th>Книга</th><th>Автор</th><th>Кол-во</th><th>Цена</th><th>Статус</th><th>Действие</th></tr>
                </thead>
                <tbody>
                <c:forEach var="order" items="${orders}">
                    <tr>
                        <td>${order.id}</td>
                        <td>${order.item.title}</td>
                        <td>${order.item.author}</td>
                        <td>${order.quantity}</td>
                        <td><fmt:formatNumber value="${order.item.price}" type="currency" currencySymbol="₽"/></td>
                        <td><span class="status status-${order.status.name().toLowerCase()}">${order.status}</span></td>
                        <td>
                            <c:if test="${order.status eq 'PENDING'}">
                                <form action="${pageContext.request.contextPath}/controller" method="post" style="display:inline">
                                    <input type="hidden" name="command" value="CANCEL_ORDER"/>
                                    <input type="hidden" name="orderId" value="${order.id}"/>
                                    <button type="submit" class="btn btn-danger btn-sm"
                                            onclick="return confirm('Отменить заказ?')">Отменить</button>
                                </form>
                            </c:if>
                        </td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
        </c:when>
        <c:otherwise><p>У вас пока нет заказов.</p></c:otherwise>
    </c:choose>
    <a href="${pageContext.request.contextPath}/controller?command=SHOW_ITEMS" class="btn btn-secondary">← К каталогу</a>
</div>
</body>
</html>
