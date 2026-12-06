# Frameworks y componentes reutilizables

## 1. Objetivo

Identificar las tecnologías utilizadas en cada capa de la aplicación y describir los componentes que permiten reutilizar código dentro del módulo de registro de fórmulas de perfumes.

## 2. Tecnologías y herramientas por capa

| Capa | Tecnología o herramienta | Función |
|---|---|---|
| Presentación | HTML | Construcción del formulario de registro. |
| Control | Jakarta Servlet 6.0 | Recibir y procesar las solicitudes del formulario. |
| Lógica de acceso a datos | JDBC | Permitir la comunicación entre Java y MySQL. |
| Persistencia | MySQL | Almacenar las fórmulas y sus ingredientes. |
| Conexión | MySQL Connector/J 9.7.0 | Controlador para conectar Java con MySQL. |
| Pruebas | JUnit 5 | Ejecutar pruebas unitarias. |
| Ejecución web | Apache Tomcat 10.1 | Desplegar y ejecutar la aplicación web. |

## 3. Frameworks y API utilizados

En el desarrollo se utilizó Jakarta Servlet 6.0 como API para gestionar las solicitudes HTTP de la aplicación web.

Apache Tomcat 10.1 funciona como contenedor de servlets y permite ejecutar la aplicación.

JDBC se utilizó como API de acceso a datos para establecer la comunicación entre Java y MySQL.

Es importante aclarar que el proyecto no utiliza frameworks como Spring o Hibernate. Se desarrolló utilizando Java, Jakarta Servlet y JDBC.

## 4. Componentes reutilizables

El módulo está organizado en clases independientes que facilitan el mantenimiento y la reutilización del código.

### 4.1 Clase Conexion

Archivo: `Conexion.java`

Responsabilidad:

- Centralizar la conexión con MySQL.
- Obtener las credenciales mediante variables de entorno.
- Proporcionar una conexión para las clases que necesitan acceder a la base de datos.

### 4.2 Clase FormulaDAO

Archivo: `FormulaDAO.java`

Responsabilidad:

- Centralizar las operaciones de acceso a datos.
- Registrar la información de las fórmulas.
- Registrar los detalles correspondientes a sus ingredientes.
- Gestionar las transacciones de base de datos.

### 4.3 Clase Formula

Archivo: `Formula.java`

Responsabilidad:

- Representar los datos principales de una fórmula.
- Mantener organizados sus atributos.
- Permitir consultar la información mediante métodos getter.

### 4.4 Clase DetalleFormula

Archivo: `DetalleFormula.java`

Responsabilidad:

- Representar los ingredientes asociados a una fórmula.
- Almacenar el identificador del insumo.
- Registrar la cantidad utilizada.

### 4.5 Clase FormulaServlet

Archivo: `FormulaServlet.java`

Responsabilidad:

- Recibir los datos enviados desde el formulario web.
- Procesar la solicitud.
- Validar la información recibida.
- Utilizar FormulaDAO para registrar la fórmula.

## 5. Beneficios de la reutilización

La separación de responsabilidades permite:

- Evitar repetir código de conexión a la base de datos.
- Facilitar el mantenimiento de la aplicación.
- Mejorar la organización del proyecto.
- Permitir que diferentes componentes utilicen las funcionalidades existentes.
- Facilitar futuras modificaciones y ampliaciones.

## 6. Conclusión

La aplicación utiliza tecnologías compatibles con Java para desarrollar una solución web organizada por capas.

La separación de las responsabilidades en clases y paquetes permite reutilizar componentes, facilita el mantenimiento y mejora la comprensión del código fuente.

La selección de herramientas responde a las necesidades del módulo de registro de fórmulas de perfumes.