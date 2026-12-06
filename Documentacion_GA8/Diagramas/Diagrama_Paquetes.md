# Diagrama de paquetes del sistema de perfumería

```mermaid
flowchart TD

    A["Sistema de perfumería"]

    A --> B["Paquete: servlet"]
    A --> C["Paquete: dao"]
    A --> D["Paquete: modelo"]
    A --> E["Paquete: conexion"]

    B --> F["FormulaServlet.java"]

    C --> G["FormulaDAO.java"]

    D --> H["Formula.java"]
    D --> I["DetalleFormula.java"]

    E --> J["Conexion.java"]

    B --> C
    B --> D
    C --> D
    C --> E
```