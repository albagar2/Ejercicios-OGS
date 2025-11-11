<%-- 
    Document   : index.jsp
    Created on : 25-sep-2025, 14:25:10
    Author     : alejadnro
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="modelo.usuario"%>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <h1>Autentícate!</h1>
      <% usuario u=(usuario)session.getAttribute("use");
         if(session.isNew() || u==null)
       {out.println(" <form name='miforumlario' "
               + "action='s1' method='post'>");
       out.println("usuario: <input type='text' name='usuario'><br>");
       out.println("password: <input type='password' name='pass'><br>");
       out.println("<button >Intro</button>"); 
       
       out.println("</form>");}
       else{
       out.println(u.getNameuser());
       out.println(" <form name='miformulario2' " + "action='cerrar' method='post'>");
       out.println("<button type='submit'>Cerrar</button>");
       out.println("</form>");
       }
       
        %>
    </body>
</html>
