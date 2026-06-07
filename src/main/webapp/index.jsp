<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Survey Home</title>
    <%-- 현재 웹 어플리케이션 기본경로/css/style.css 위치에 있는 css 파일 연결--%>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/css/style.css">
</head>
<body>

<div class="container">
    <h2>Survey for Your Favorite Fruit</h2>

    <p>Click <b>vote</b> to join the survey.</p>
    <p>Click <b>outcome</b> for the result.</p>

    <div class="menu">
        <a href="<%= request.getContextPath() %>/vote-page">
            <span class="icon">🌳</span> VOTE
        </a>

        <a href="<%= request.getContextPath() %>/outcome">
            <span class="icon">🍁</span> OUTCOME
        </a>
    </div>

    <hr>
</div>

</body>
</html>