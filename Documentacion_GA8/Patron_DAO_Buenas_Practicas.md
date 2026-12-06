# PATRÓN DAO Y BUENAS PRÁCTICAS DE PROGRAMACIÓN

## 1. Patrón de diseño DAO

En el módulo de registro de fórmulas de perfumes se utiliza el patrón DAO (Data Access Object), que permite separar las operaciones de acceso a la base de datos de la lógica de control de la aplicación.

## 2. Implementación del patrón DAO

La clase `FormulaDAO` se encarga de realizar las operaciones necesarias para registrar la información de las fórmulas en MySQL.

La clase `FormulaServlet` recibe la información enviada desde el formulario y utiliza `FormulaDAO` para almacenar los datos.

La clase `Conexion` permite establecer la comunicación con la base de datos mediante JDBC.

## 3. Ventajas del patrón DAO

- Separa el acceso a los datos de la lógica del sistema.
- Facilita el mantenimiento del código.
- Permite reutilizar las operaciones de almacenamiento.
- Mejora la organización del proyecto.
- Facilita futuras modificaciones de la base de datos.

## 4. Buenas prácticas de programación aplicadas

### 4.1. Organización del código

El proyecto está organizado en paquetes que separan los servlets, las clases DAO, los modelos y las conexiones.

### 4.2. Uso de nombres descriptivos

Se utilizan nombres como `FormulaServlet`, `FormulaDAO`, `Formula` y `DetalleFormula`, que permiten identificar la responsabilidad de cada clase.

### 4.3. Separación de responsabilidades

Cada clase cumple una función específica dentro del módulo, evitando concentrar toda la lógica del sistema en un solo archivo.

### 4.4. Uso de consultas preparadas

Se utilizan instrucciones `PreparedStatement` para enviar los datos a MySQL mediante parámetros, evitando construir las consultas SQL concatenando directamente los valores recibidos.

### 4.5. Manejo de transacciones

El registro de la fórmula y sus detalles utiliza transacciones para mantener la integridad de la información. Si ocurre un error durante el proceso, se puede realizar una reversión mediante `rollback`.

### 4.6. Validación de datos

El sistema realiza validaciones sobre la información recibida antes de intentar almacenarla en la base de datos.

## 5. Resultado

La utilización del patrón DAO y las buenas prácticas contribuyen a que el módulo de registro de fórmulas tenga un código organizado, reutilizable y más fácil de mantener.