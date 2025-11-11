<%-- 
    Document   : index
    Created on : 6 oct 2025, 8:43:14
    Author     : bacia
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <%  String mensaje = (String)request.getAttribute("mensaje");
            %>
        <h1>Matriz Mágica!</h1>
        <form action="s1" method='post'>
            Número matriz inicial:
            <input type="number" name="numero">
            <button type="submit">Enter</button>
            
        </form>
        <%
        if(mensaje!=null){
        out.println(mensaje);
        }
        %>
        
    </body>
</html>
