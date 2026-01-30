<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Вопрос ${questionNum}</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; }
        .container { max-width: 600px; margin: auto; border: 1px solid #ccc; padding: 20px; border-radius: 10px; }
        .option { margin-bottom: 10px; }
        .btn { background: #28a745; color: white; padding: 10px 20px; border: none; border-radius: 5px; cursor: pointer; }
    </style>
</head>
<body>
<div class="container">
    <h2>Вопрос ${questionNum} из 10</h2>
    <p>${question.text}</p>
    <form action="quiz" method="post">
        <c:forEach var="option" items="${question.options}" varStatus="status">
            <div class="option">
                <input type="radio" name="answer" value="${status.index}" id="opt${status.index}" required>
                <label for="opt${status.index}">${option}</label>
            </div>
        </c:forEach>
        <button type="submit" class="btn">Ответить</button>
    </form>
</div>
</body>
</html>

