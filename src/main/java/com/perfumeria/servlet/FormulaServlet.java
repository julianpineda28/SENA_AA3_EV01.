package com.perfumeria.servlet;

import com.perfumeria.modelo.Formula;
import com.perfumeria.modelo.DetalleFormula;
import com.perfumeria.dao.FormulaDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/registrar-formula")
public class FormulaServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        try {
            // Recibir los datos generales.
            String nombre = request.getParameter("nombreFormula").trim();
            String version = request.getParameter("versionFormula").trim();
            String fechaTexto = request.getParameter("fechaCreacion");
            String observaciones = request.getParameter("observaciones");
            String perfumeTexto = request.getParameter("idPerfume");

            if (nombre.isEmpty() || version.isEmpty()
                    || fechaTexto == null || fechaTexto.isEmpty()
                    || perfumeTexto == null || perfumeTexto.isEmpty()) {
                response.sendError(400, "Complete los datos obligatorios.");
                return;
            }

            if (nombre.length() > 100 || version.length() > 20
                    || (observaciones != null && observaciones.length() > 255)) {
                response.sendError(400, "Se superó la longitud permitida.");
                return;
            }

            LocalDate fecha = LocalDate.parse(fechaTexto);
            int idPerfume = Integer.parseInt(perfumeTexto);

            if (idPerfume <= 0) {
                response.sendError(400, "Seleccione un perfume válido.");
                return;
            }

            if (observaciones == null || observaciones.isBlank()) {
                observaciones = null;
            }

            // Crear el objeto fórmula.
            Formula formula = new Formula(
                    0, nombre, version, fecha, observaciones, idPerfume
            );

            // Recibir los ingredientes seleccionados.
            String[] insumos = request.getParameterValues("idInsumo");
            String[] cantidades = request.getParameterValues(
                    "cantidadIngrediente");

            List<DetalleFormula> detalles = new ArrayList<>();

            if (insumos != null && cantidades != null
                    && insumos.length == cantidades.length) {

                for (int i = 0; i < insumos.length; i++) {

                    // Permitir que los espacios de ingredientes vacíos se ignoren.
                    if (insumos[i].isBlank() && cantidades[i].isBlank()) {
                        continue;
                    }

                    if (insumos[i].isBlank() || cantidades[i].isBlank()) {
                        response.sendError(
                                400, "Complete el ingrediente y su cantidad."
                        );
                        return;
                    }

                    int idInsumo = Integer.parseInt(insumos[i]);
                    double cantidad = Double.parseDouble(cantidades[i]);

                    if (idInsumo <= 0 || !Double.isFinite(cantidad)
                            || cantidad <= 0) {
                        response.sendError(
                                400, "Verifique los ingredientes y sus cantidades."
                        );
                        return;
                    }

                    detalles.add(new DetalleFormula(
                            0, 0, idInsumo, cantidad
                    ));
                }
            }

            if (detalles.isEmpty()) {
                response.sendError(
                        400, "Debe seleccionar al menos un ingrediente."
                );
                return;
            }

            // Guardar la fórmula y sus ingredientes en MySQL.
            FormulaDAO dao = new FormulaDAO();

            int idGenerado = dao.registrarFormula(formula, detalles);

            response.getWriter().println("<h1>Fórmula registrada correctamente</h1>");
            response.getWriter().println(
                    "<p>Número de fórmula: " + idGenerado + "</p>"
            );

        } catch (NumberFormatException
                | java.time.format.DateTimeParseException e) {

            response.sendError(400, "Verifique los números y la fecha.");

        } catch (Exception e) {

            e.printStackTrace();

            response.sendError(
                    500, "No fue posible registrar la fórmula."
            );
        }
    }
}