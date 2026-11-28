package com.perfumeria.dao;

import com.perfumeria.conexion.Conexion;
import com.perfumeria.modelo.Formula;
import com.perfumeria.modelo.DetalleFormula;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

// Se encarga de guardar las fórmulas en MySQL.
public class FormulaDAO {

    // Registra una fórmula y sus ingredientes.
    public int registrarFormula(
            Formula formula, List<DetalleFormula> detalles)
            throws SQLException {

        String sqlFormula = """
                INSERT INTO FORMULA
                (NombreFormula, VersionFormula, FechaCreacion,
                 Observaciones, idPerfume)
                VALUES (?, ?, ?, ?, ?)
                """;

        String sqlDetalle = """
                INSERT INTO DETALLEFORMULA
                (IdFormula, IdInsumo, Cantidad)
                VALUES (?, ?, ?)
                """;

        if (detalles == null || detalles.isEmpty()) {
            throw new SQLException(
                    "La fórmula debe tener al menos un ingrediente.");
        }

        try (Connection conexion = Conexion.conectar()) {

            conexion.setAutoCommit(false);

            try {
                int idFormula;

                // Guarda la fórmula y obtiene su identificador.
                try (PreparedStatement consulta = conexion.prepareStatement(
                        sqlFormula, PreparedStatement.RETURN_GENERATED_KEYS)) {

                    consulta.setString(1, formula.getNombreFormula());
                    consulta.setString(2, formula.getVersionFormula());
                    consulta.setDate(3,
                            java.sql.Date.valueOf(formula.getFechaCreacion()));
                    consulta.setString(4, formula.getObservaciones());
                    consulta.setInt(5, formula.getIdPerfume());

                    consulta.executeUpdate();

                    try (ResultSet resultado = consulta.getGeneratedKeys()) {
                        if (!resultado.next()) {
                            throw new SQLException(
                                    "No se pudo obtener el ID de la fórmula.");
                        }

                        idFormula = resultado.getInt(1);
                    }
                }

                // Guarda cada ingrediente relacionado con la fórmula.
                try (PreparedStatement consulta = conexion.prepareStatement(
                        sqlDetalle)) {

                    for (DetalleFormula detalle : detalles) {

                        if (!Double.isFinite(detalle.getCantidad())
                                || detalle.getCantidad() <= 0) {
                            throw new SQLException(
                                    "La cantidad del ingrediente debe ser mayor que cero.");
                        }

                        consulta.setInt(1, idFormula);
                        consulta.setInt(2, detalle.getIdInsumo());
                        consulta.setDouble(3, detalle.getCantidad());

                        consulta.executeUpdate();
                    }
                }

                // Confirma el registro de la fórmula y sus ingredientes.
                conexion.commit();

                return idFormula;

            } catch (SQLException e) {
                // Si algo falla, cancela todos los registros.
                conexion.rollback();
                throw e;
            }
        }
    }
}