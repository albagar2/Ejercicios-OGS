<%-- 
    Document   : index
    Created on : 6 nov 2025, 14:50:20
    Author     : bacia
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>

<% Cookie[] lc = request.getCookies();
    String color = "";
    for(Cookie c : lc){
        if (c.getName().equals("Color")) {
                color = c.getValue();
        }
    }
        
        

%>

<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body style="background-color: <% out.println(color); %>">
        
    </body>
    <body style="background-color: <% (color); %>">
        
    </body>
</html>
