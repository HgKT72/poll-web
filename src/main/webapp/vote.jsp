<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.ArrayList" %>
<%@ page import="com.example.pollweb.model.Fruit" %>

<%
    ArrayList<Fruit> fruitList = (ArrayList<Fruit>) request.getAttribute("fruitList");
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Vote</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/css/style.css">
</head>
<body>

<div class="container">
    <form action="<%= request.getContextPath() %>/vote" method="post">
        <h3 class="blue">Select your favorite fruit.</h3>

        <div class="radio-area">
            <%
                if (fruitList != null) {
                    for (int i = 0; i < fruitList.size(); i++) {
                        Fruit fruit = fruitList.get(i);
            %>
            <label>
                <input type="radio"
                       name="fruitId"
                       value="<%= fruit.getFruitId() %>"
                    <%= i == 0 ? "checked" : "" %>>
                <%= fruit.getName() %>
            </label>
            <%
                    }
                }
            %>
        </div>

        <br>
        <input type="submit" value="VOTE">
    </form>

    <hr>
</div>

</body>
</html>