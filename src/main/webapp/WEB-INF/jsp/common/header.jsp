<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<header class="site-header">
    <nav>
        <a href="${pageContext.request.contextPath}/controller?command=SHOW_ITEMS" class="nav-brand">📚 Книжный магазин</a>
        <div class="nav-links">
            <c:choose>
                <c:when test="${not empty sessionScope.user}">
                    <span class="nav-user">👤 ${sessionScope.user.username}</span>
                    <a href="${pageContext.request.contextPath}/controller?command=SHOW_USER_ORDERS">Мои заказы</a>
                    <a href="${pageContext.request.contextPath}/controller?command=LOGOUT">Выйти</a>
                </c:when>
                <c:otherwise>
                    <a href="${pageContext.request.contextPath}/controller?command=LOGIN">Войти</a>
                    <a href="${pageContext.request.contextPath}/controller?command=REGISTER">Регистрация</a>
                </c:otherwise>
            </c:choose>
        </div>
    </nav>
</header>