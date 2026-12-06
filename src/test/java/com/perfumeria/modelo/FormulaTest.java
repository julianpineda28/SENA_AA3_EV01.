package com.perfumeria.modelo;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class FormulaTest {

    @Test
    void debeCrearFormulaConDatosCorrectos() {

        // Preparar los datos de prueba.
        Formula formula = new Formula(
                1,
                "Prueba de perfume",
                "1.0",
                LocalDate.of(2026, 12, 6),
                "Prueba unitaria",
                3
        );

        // Comprobar que los datos sean correctos.
        assertEquals(1, formula.getIdFormula());
        assertEquals("Prueba de perfume", formula.getNombreFormula());
        assertEquals("1.0", formula.getVersionFormula());
        assertEquals(
                LocalDate.of(2026, 12, 6),
                formula.getFechaCreacion()
        );
        assertEquals("Prueba unitaria", formula.getObservaciones());
        assertEquals(3, formula.getIdPerfume());
    }
}
    

