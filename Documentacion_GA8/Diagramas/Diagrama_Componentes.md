# Diagrama de componentes del módulo de registro de fórmulas

```mermaid
flowchart TD

    A["Formulario HTML<br/>formulario.html"]

    B["FormulaServlet<br/>Recepción y validación"]

    C["FormulaDAO<br/>Almacenamiento de datos"]

    D["Formula<br/>Modelo de fórmula"]

    E["DetalleFormula<br/>Modelo de ingredientes"]

    F["Conexion<br/>Conexión JDBC"]

    G[("Base de datos MySQL<br/>perfumeria_db")]

    A -->|Envía datos HTTP POST| B

    B -->|Utiliza| C

    B -->|Crea objetos| D
    B -->|Crea objetos| E

    C -->|Utiliza| D
    C -->|Utiliza| E

    C -->|Solicita conexión| F

    F -->|JDBC| G

    C -->|Guarda fórmula e ingredientes| G
```