<%-- 
    Document   : menu
    Created on : May 23, 2026, 1:06:58 PM
    Author     : shin
--%>

<%@page import="dto.Customer"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<% //khu v?c này dung` de? code java
    Customer us = (Customer)session.getAttribute("USER");
    if (us == null) {
        response.sendRedirect("index.html");
        } else {
%>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <ul>
            <li>welcome <% out.print(us.getFullname()); %> </li>
            <li><a href="LogoutController">Log out</a>
            <li><a href="">Manage car</a>
                <ul>
                    <li><a href="#"> Add a car</a></li>
                    <li><a href="GetAllCarController"> Update a car</a></li>
                </ul>
            </li>
            <li><a href="#"> View profile</a></li>
            <li>Booking history</li>
            <li>Carwash history</li>
            <li>......</li>
        </ul>
    </body>
</html>
<% 
    } 
%>