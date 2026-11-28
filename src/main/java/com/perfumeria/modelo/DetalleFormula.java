package com.perfumeria.modelo;

// Representa un ingrediente que pertenece a una fórmula.
public class DetalleFormula {

    private int idDetalle;
    private int idFormula;
    private int idInsumo;
    private double cantidad;

    // Constructor del detalle de la fórmula.
    public DetalleFormula(int idDetalle, int idFormula,
                          int idInsumo, double cantidad) {

        this.idDetalle = idDetalle;
        this.idFormula = idFormula;
        this.idInsumo = idInsumo;
        this.cantidad = cantidad;
    }

    public int getIdDetalle() {
        return idDetalle;
    }

    public int getIdFormula() {
        return idFormula;
    }

    public int getIdInsumo() {
        return idInsumo;
    }

    public double getCantidad() {
        return cantidad;
    }
}