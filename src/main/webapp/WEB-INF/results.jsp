<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Результаты</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; text-align: center; }
        .container { max-width: 600px; margin: auto; border: 1px solid #ccc; padding: 20px; border-radius: 10px; }
        .score { font-size: 24px; font-weight: bold; margin: 20px 0; }
        .btn { display: inline-block; background: #007BFF; color: white; padding: 10px 20px; text-decoration: none; border-radius: 5px; }
    </style>
</head>
<body>
<div class="container">
    <h1>Квиз окончен!</h1>
    <p>Твой результат:</p>
    <div class="score">${score} из 10</div>
    <p>
        <c:choose>
            <c:when test="${score == 10}">Великолепно! Ты настоящий знаток сказок!</c:when>
            <c:when test="${score >= 7}">Хороший результат! Ты почти всё знаешь.</c:when>
            <c:otherwise>Неплохо, но стоит перечитать любимые сказки.</c:otherwise>
        </c:choose>
    </p>
    <a href="quiz?action=restart" class="btn">Пройти заново</a>
</div>
</body>
</html>

