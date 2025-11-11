<%-- 
    Document   : autenticado
    Created on : 29 sept 2025, 10:27:45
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

        <% out.println("Hola " + request.getAttribute("usuariocorrecto") + " " +
                request.getAttribute("usuarioincorrecto") +  "  es incorrecto"); %>

    </body>
</html>
