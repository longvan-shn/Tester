<%@page import="dto.Customer"%>
<!DOCTYPE html>
<!--
Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Html.html to edit this template
-->
<% //khu v?c này dung` de? code java
    Customer us = (Customer)session.getAttribute("USER");
    if (us == null) {
        response.sendRedirect("index.html");
        } else {
%>
<html>
    <head>
        <title>TODO supply a title</title>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
    </head>
    <body>
        <jsp:include page="menu.jsp"/>
    </body>
</html>
<%
    }
%>