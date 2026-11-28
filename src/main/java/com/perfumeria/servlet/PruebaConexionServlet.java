package com.perfumeria.servlet;

import com.perfumeria.conexion.Conexion;
import java.sql.Connection;
import java.sql.SQLException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

// Define la dirección que utilizaremos para probar la conexión.
@WebServlet("/probar-conexion")
public class PruebaConexionServlet extends HttpServlet {

    // Atiende las solicitudes que llegan mediante el método GET.
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, java.io.IOException {

        response.setContentType("text/html;charset=UTF-8");
        try {
    Class.forName("com.mysql.cj.jdbc.Driver");

    try (Connection conexion = Conexion.conectar()) {
        response.getWriter().println("<h1>Conexion con MySQL exitosa</h1>");
    }

} catch (Exception e) {
    e.printStackTrace();
    response.getWriter().println("<h1>Error al conectar con MySQL</h1>");
    response.getWriter().println("<p>" + e.getMessage() + "</p>");
}
    }
}