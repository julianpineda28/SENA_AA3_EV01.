# ARQUITECTURA POR CAPAS

## 1. Descripción

El módulo de registro de fórmulas de perfumes está organizado por capas para separar las responsabilidades del sistema y facilitar su mantenimiento.

## 2. Capas del sistema

### 2.1. Capa de presentación

Está representada por el archivo `formulario.html`.

Su función es mostrar el formulario donde el usuario ingresa los datos de la fórmula, selecciona el perfume y registra los ingredientes con sus cantidades.

### 2.2. Capa de control

Está representada por la clase `FormulaServlet`.

Su función es recibir la información enviada desde el formulario, procesar los datos, realizar las validaciones correspondientes y comunicarse con la capa de acceso a datos.

### 2.3. Capa de acceso a datos

Está representada por la clase `FormulaDAO`.

Su función es ejecutar las operaciones necesarias para almacenar la información de la fórmula y sus detalles en la base de datos.

### 2.4. Capa de modelo

Está representada por las clases `Formula` y `DetalleFormula`.

Su función es representar la información de la fórmula y los ingredientes que hacen parte de ella.

### 2.5. Capa de conexión

Está representada por la clase `Conexion`.

Su función es establecer la conexión entre la aplicación Java y la base de datos MySQL mediante JDBC.

## 3. Flujo de comunicación

El usuario ingresa los datos en el formulario HTML. La información es enviada a `FormulaServlet`, que procesa los datos y utiliza `FormulaDAO` para realizar el almacenamiento.

`FormulaDAO` utiliza las clases del modelo y solicita una conexión mediante `Conexion` para comunicarse con MySQL.

## 4. Ventajas de la arquitectura

- Permite separar las responsabilidades del software.
- Facilita la identificación de errores.
- Mejora la organización del código.
- Facilita el mantenimiento y futuras modificaciones.
- Permite trabajar con componentes independientes.

## 5. Resultado

La organización por capas permite que el módulo de registro de fórmulas tenga una estructura clara, ordenada y más sencilla de mantener.