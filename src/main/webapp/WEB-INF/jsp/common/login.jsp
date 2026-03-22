<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <title>Вход — Книжный магазин</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="container">
    <h1>Книжный магазин</h1>
    <div class="form-box">
        <h2>Вход в систему</h2>
        <c:if test="${not empty errorMessage}">
            <div class="error">${errorMessage}</div>
        </c:if>
        <c:if test="${param.registered eq 'true'}">
            <div class="success">Регистрация прошла успешно! Войдите в систему.</div>
        </c:if>
        <form action="${pageContext.request.contextPath}/controller" method="post">
            <input type="hidden" name="command" value="LOGIN"/>
            <div class="form-group">
                <label>Имя пользователя:</label>
                <input type="text" name="username" required minlength="3" maxlength="50"
                       pattern="[\w\u0400-\u04FF_\-]{3,50}"
                       title="3-50 символов: буквы, цифры, _ -"/>
            </div>
            <div class="form-group">
                <label>Пароль:</label>
                <input type="password" name="password" required minlength="6" maxlength="50"/>
            </div>
            <button type="submit" class="btn">Войти</button>
        </form>
        <p>Нет аккаунта? <a href="${pageContext.request.contextPath}/controller?command=REGISTER">Зарегистрироваться</a></p>
    </div>
</div>
</body>
</html>
