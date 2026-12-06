```mermaid
classDiagram

    class FormulaServlet {
        +doPost(request, response)
    }

    class FormulaDAO {
        +registrarFormula(formula, detalles)
    }

    class Conexion {
        +conectar() Connection
    }

    class Formula {
        -int idFormula
        -String nombreFormula
        -String versionFormula
        -LocalDate fechaCreacion
        -String observaciones
        -int idPerfume
        +getters()
    }

    class DetalleFormula {
        -int idDetalle
        -int idFormula
        -int idInsumo
        -double cantidad
        +getters()
    }

    FormulaServlet --> FormulaDAO : utiliza
    FormulaServlet --> Formula : crea
    FormulaServlet --> DetalleFormula : crea
    FormulaDAO --> Conexion : solicita conexion
    FormulaDAO --> Formula : recibe datos
    FormulaDAO --> DetalleFormula : registra detalles
    Formula "1" --> "0..*" DetalleFormula : contiene
```