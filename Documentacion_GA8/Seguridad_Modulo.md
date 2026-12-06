# MECANISMOS DE SEGURIDAD DEL MÓDULO

## 1. Introducción

El módulo de registro de fórmulas de perfumes incorpora diferentes mecanismos de validación y control para proteger la integridad de la información y reducir errores durante el almacenamiento de los datos.

## 2. Validación de datos

La clase `FormulaServlet` realiza validaciones antes de almacenar la información:

- Comprueba que los campos obligatorios estén completos.
- Controla la longitud máxima del nombre, la versión y las observaciones.
- Verifica que la fecha tenga un formato válido.
- Comprueba que el identificador del perfume sea positivo.
- Valida que los ingredientes tengan sus respectivas cantidades.
- Evita registrar cantidades iguales o inferiores a cero.
- Comprueba que las cantidades sean valores numéricos finitos.
- Exige que la fórmula tenga al menos un ingrediente.

## 3. Protección de consultas SQL

La clase `FormulaDAO` utiliza `PreparedStatement` para ejecutar las consultas SQL mediante parámetros.

Esta práctica ayuda a prevenir ataques de inyección SQL cuando los valores se vinculan correctamente a los parámetros.

## 4. Integridad de la información

El módulo utiliza transacciones mediante los métodos `commit()` y `rollback()`.

- `commit()`: confirma los cambios cuando el registro se realiza correctamente.
- `rollback()`: revierte los cambios cuando ocurre un error durante la transacción.

Esto ayuda a evitar registros incompletos de fórmulas y sus ingredientes.

## 5. Manejo de errores

La clase `FormulaServlet` controla errores relacionados con números, fechas y excepciones generales.

Cuando se presentan datos incorrectos, el sistema responde con un código HTTP 400. Cuando ocurre un error inesperado durante el procesamiento, responde con un código HTTP 500.

## 6. Codificación de caracteres

Se utiliza UTF-8 para procesar correctamente caracteres especiales, tildes y la letra ñ.

## 7. Aspectos pendientes de fortalecer

Como parte de las mejoras futuras se propone:

- Evitar almacenar credenciales de conexión directamente en el código fuente.
- Utilizar variables de entorno o mecanismos seguros de configuración.
- Implementar autenticación y autorización si el sistema se habilita para diferentes usuarios.
- Evitar mostrar información técnica sensible en los mensajes de error.

## 8. Conclusión

El módulo cuenta con validaciones de entrada, consultas preparadas, control de transacciones y manejo de excepciones. Estos mecanismos contribuyen a proteger la integridad de la información y mejorar la confiabilidad del proceso de registro de fórmulas.