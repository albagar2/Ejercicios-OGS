<%-- 
    Document   : index
    Created on : 29 sept 2025, 8:50:27
    Author     : bacia
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <h1>Hello World!</h1>
        <!<!-- IMPORTANTE en el method va con comillas simple --> 
        <form name="formulario" action="server1" method='post'>
            Usuario: <input type="text" name="user"/>
            Password <input type="password" name="passwd"/>
             <button>Pulsar</button>
        </form>
    </body>
</html>
