<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <title>Регистрация — Книжный магазин</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="container">
    <h1>Книжный магазин</h1>
    <div class="form-box">
        <h2>Регистрация</h2>
        <c:if test="${not empty errorMessage}">
            <div class="error">${errorMessage}</div>
        </c:if>
        <form action="${pageContext.request.contextPath}/controller" method="post">
            <input type="hidden" name="command" value="REGISTER"/>
            <div class="form-group">
                <label>Имя пользователя:</label>
                <input type="text" name="username" required minlength="3" maxlength="50"/>
            </div>
            <div class="form-group">
                <label>Email:</label>
                <input type="email" name="email" required maxlength="100"/>
            </div>
            <div class="form-group">
                <label>Пароль:</label>
                <input type="password" name="password" required minlength="6" maxlength="50"/>
            </div>
            <button type="submit" class="btn">Зарегистрироваться</button>
        </form>
        <p>Уже есть аккаунт? <a href="${pageContext.request.contextPath}/controller?command=LOGIN">Войти</a></p>
    </div>
</div>
</body>
</html>
