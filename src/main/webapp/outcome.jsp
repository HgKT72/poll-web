<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.ArrayList" %>
<%@ page import="com.example.pollweb.model.Fruit" %>

<%
    ArrayList<Fruit> fruitList = (ArrayList<Fruit>) request.getAttribute("fruitList");
    Fruit selectedFruit = (Fruit) request.getAttribute("selectedFruit");

    int total = 0;
    //전체 투표수 계산
    if (fruitList != null) {
        for (Fruit fruit : fruitList) {
            total += fruit.getVoteCount();
        }
    }
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Survey Outcome</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/css/style.css">
</head>
<body>

<div class="container">
    <h2 class="blue">Survey Outcome</h2>

    <div class="result-area">
        <%
            if (fruitList != null) {
                for (Fruit fruit : fruitList) {
        %>
        <div class="result-row">
            <span class="fruit-name"><%= fruit.getName() %>:</span>
            <span class="percent"><%= fruit.getRate() %>%</span>

            <div class="bar-wrap">
                <div class="bar" style="width:<%= fruit.getRate() %>%;"></div>
            </div>
        </div>
        <%
                }
            }
        %>
    </div>

    <%
        if (selectedFruit != null) {
    %>
    <p class="blue">You chose <b><%= selectedFruit.getName() %></b>.</p>
    <%
        }
    %>

    <p>
        <span class="red"><%= total %></span>
        participant(s) join the survey.
    </p>

    <p>
        <%--홈으로 돌아가는 링크--%>
        <a href="<%= request.getContextPath() %>/home">Home</a>
    </p>
</div>

</body>
</html>