# MAPA DE NAVEGACIÓN

## Módulo: Registro de fórmulas de perfumes

### 1. Descripción

El mapa de navegación representa el recorrido que realiza el usuario para registrar una fórmula de perfume en el sistema.

### 2. Flujo de navegación

```mermaid
flowchart TD
    A["Inicio del módulo"]
    B["Abrir formulario de registro"]
    C["Ingresar información general"]
    D["Seleccionar perfume"]
    E["Ingresar ingredientes y cantidades"]
    F["Enviar formulario"]
    G["Validación de datos en FormulaServlet"]
    H["Almacenamiento mediante FormulaDAO"]
    I[("Base de datos MySQL")]
    J["Mostrar mensaje de registro exitoso"]
    K["Mostrar mensaje de error"]

    A --> B
    B --> C
    C --> D
    D --> E
    E --> F
    F --> G
    G -->|Datos válidos| H
    G -->|Datos incorrectos| K
    H --> I
    I --> J
```

### 3. Explicación del recorrido

1. El usuario ingresa al formulario de registro de fórmulas.
2. Ingresa la información general de la formulación.
3. Selecciona el perfume asociado.
4. Registra los ingredientes y sus cantidades.
5. Envía la información mediante el formulario.
6. FormulaServlet recibe y valida los datos.
7. FormulaDAO realiza el almacenamiento en MySQL.
8. El sistema informa si el registro fue exitoso o si ocurrió un error.

### 4. Resultado esperado

El usuario puede completar el proceso de registro de una fórmula siguiendo una secuencia organizada de pasos.