package com.perfumeria.modelo;

import java.time.LocalDate;

// Representa una formulación de perfume.
public class Formula {

    private int idFormula;
    private String nombreFormula;
    private String versionFormula;
    private LocalDate fechaCreacion;
    private String observaciones;
    private int idPerfume;

    // Constructor de la formulación.
    public Formula(int idFormula, String nombreFormula,
                   String versionFormula, LocalDate fechaCreacion,
                   String observaciones, int idPerfume) {

        this.idFormula = idFormula;
        this.nombreFormula = nombreFormula;
        this.versionFormula = versionFormula;
        this.fechaCreacion = fechaCreacion;
        this.observaciones = observaciones;
        this.idPerfume = idPerfume;
    }

    public int getIdFormula() {
        return idFormula;
    }

    public String getNombreFormula() {
        return nombreFormula;
    }

    public String getVersionFormula() {
        return versionFormula;
    }

    public LocalDate getFechaCreacion() {
        return fechaCreacion;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public int getIdPerfume() {
        return idPerfume;
    }
}