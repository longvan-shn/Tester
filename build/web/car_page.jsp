<%@page import="java.util.ArrayList"%>
<%@page import="java.util.List"%>
<%@page import="dto.Car"%>
<!DOCTYPE html>
<!--
Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Html.html to edit this template
-->
<%
    //lay' ds car trong request do file GetAllCarController ta.o ra
    List<Car> list = (ArrayList)request.getAttribute("LISTCARS");
    if (list != null && !list.isEmpty()) {  
%>
<html>
    <head>
        <title>TODO supply a title</title>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
    </head>
    <body>
        <jsp:include page="menu.jsp"/>
        <h1>DS xe cua ban</h1>
        <table>
            <tr>
                <th>Bien so xe</th>
                <th>Thuong hieu</th>
                <th>Model</th>
                <th>Mau</th>
            </tr>
            <%
                for (Car c: list) {
            %>
            <tr>
                <td><% out.print(c.getLicensePlate()); %></td>
                <td><% out.print(c.getBrand()); %></td>
                <td><% out.print(c.getModel()); %></td>
                <td><% out.print(c.getColor()); %></td>
                <td><a href="#">edit</a></td>
            </tr>
            <%
                }
            %>
        </table>
    </body>
</html>
<% 
    } 
%>