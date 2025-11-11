/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import conex.ConnMySQL;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 *
 * @author bacia
 */
@WebServlet(name = "s1", urlPatterns = {"/s1"})
public class s1 extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");

        try (PrintWriter out = response.getWriter()) {

            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet s1</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet s1 at " + request.getContextPath() + "</h1>");

            try (Connection miconexion = new ConnMySQL().getConnection()) {

                // 🔹 INSERTAR un registro
                String sqlInsert = "INSERT INTO usuario (id, user, pass) VALUES (?, ?, ?)";
                try (PreparedStatement ps = miconexion.prepareStatement(sqlInsert)) {
                    ps.setInt(1, 3); // ejemplo id = 1
                    ps.setString(2, "alba");
                    ps.setString(3, "aa");

                    int filasAfectadas = ps.executeUpdate();

                    if (filasAfectadas > 0) {
                        out.println("<p>✅ Registro insertado correctamente.</p>");
                    } else {
                        out.println("<p>⚠️ No se insertó ningún registro.</p>");
                    }
                }

                // 🔹 MOSTRAR registros
                try (Statement instruccion = miconexion.createStatement();
                     ResultSet result = instruccion.executeQuery("SELECT id, user, pass FROM usuario")) {

                    out.println("<h2>Usuarios registrados:</h2>");
                    while (result.next()) {
                        int id = result.getInt("id");
                        String user = result.getString("user");
                        String pass = result.getString("pass");

                        out.println("<p>ID: " + id + " | Usuario: " + user + " | Contraseña: " + pass + "</p>");
                    }
                }

            } catch (SQLException e) {
                out.println("<p style='color:red;'>Error de base de datos: " + e.getMessage() + "</p>");
                e.printStackTrace();
            }

            out.println("</body>");
            out.println("</html>");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }
}
