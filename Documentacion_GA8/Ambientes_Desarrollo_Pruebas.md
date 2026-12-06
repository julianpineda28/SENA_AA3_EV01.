# Ambientes de desarrollo y pruebas

## 1. Objetivo

Documentar las herramientas, tecnologías y configuraciones utilizadas para desarrollar, ejecutar y probar el módulo de registro de fórmulas de perfumes.

## 2. Ambiente de desarrollo

El ambiente de desarrollo corresponde al equipo y las herramientas utilizadas para construir y modificar el software.

| Elemento | Herramienta o tecnología |
|---|---|
| Sistema operativo | Windows 11 |
| Editor de código | Visual Studio Code |
| Lenguaje de programación | Java |
| Versión de Java | JDK 26 |
| Gestión del proyecto | Apache Maven 3.9.16 |
| Servidor web | Apache Tomcat 10.1 |
| Base de datos | MySQL |
| Conector de base de datos | MySQL Connector/J 9.7.0 |
| API web | Jakarta Servlet 6.0 |
| Pruebas unitarias | JUnit 5 |

## 3. Ambiente de ejecución

Para ejecutar la aplicación se utiliza Apache Tomcat 10.1, que permite desplegar el archivo WAR generado por Maven.

La aplicación se conecta a una base de datos MySQL mediante JDBC y el controlador MySQL Connector/J.

La conexión utiliza variables de entorno de Windows para obtener el usuario y la contraseña de la base de datos, evitando almacenar estas credenciales directamente en el código fuente.

La dirección local utilizada para acceder al formulario es:

`http://localhost:8080/sistema-perfumeria/formulario.html`

## 4. Ambiente de pruebas

Se utilizaron dos mecanismos para verificar el funcionamiento del módulo:

### 4.1 Pruebas unitarias

Se incorporó JUnit 5 al proyecto mediante Maven.

Se creó la clase `FormulaTest.java`, ubicada en:

`src/test/java/com/perfumeria/modelo/`

Esta prueba verifica la creación de un objeto Formula y comprueba que sus atributos se consulten correctamente.

La ejecución se realiza mediante el comando:

`mvn clean test`

Resultado obtenido:

- Pruebas ejecutadas: 1.
- Fallos: 0.
- Errores: 0.
- Pruebas omitidas: 0.

### 4.2 Pruebas funcionales del formulario

Se realizaron validaciones directamente en la aplicación web:

- Campo obligatorio sin diligenciar.
- Ingreso de una cantidad negativa.
- Ingreso de texto en un campo destinado a cantidades.
- Registro correcto de una fórmula con sus ingredientes.

También se verificó la persistencia de la información en MySQL.

## 5. Configuración de la base de datos

La aplicación utiliza el esquema:

`perfumeria_db`

La conexión se realiza mediante JDBC desde la clase `Conexion.java`.

Las variables de entorno utilizadas son:

- `DB_USER`: usuario de conexión a MySQL.
- `DB_PASSWORD`: contraseña de conexión a MySQL.

## 6. Resultado

La configuración de los ambientes permitió desarrollar, ejecutar y probar el módulo de registro de fórmulas de perfumes.

Las herramientas utilizadas facilitaron la compilación del proyecto, el despliegue en Tomcat, la conexión con MySQL y la ejecución de pruebas unitarias y funcionales.