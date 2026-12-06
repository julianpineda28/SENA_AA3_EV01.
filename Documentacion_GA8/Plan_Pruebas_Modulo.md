# PLAN DE PRUEBAS DEL MÓDULO

## 1. Objetivo

Verificar el funcionamiento del módulo de registro de fórmulas de perfumes, comprobando que los datos ingresados sean procesados correctamente y almacenados en la base de datos MySQL.

## 2. Ambiente de pruebas

- Sistema operativo: Windows 11.
- Lenguaje de programación: Java.
- Entorno de desarrollo: Visual Studio Code.
- Servidor web: Apache Tomcat 10.1.
- Base de datos: MySQL.
- Herramienta de administración de base de datos: MySQL Workbench.

## 3. Prueba de integración realizada

**Código:** PI-01.

**Nombre:** Registro exitoso de una fórmula.

**Procedimiento:**
1. Iniciar el servidor Apache Tomcat.
2. Abrir el formulario de registro de fórmulas.
3. Ingresar los datos generales de la fórmula.
4. Seleccionar el perfume correspondiente.
5. Ingresar tres ingredientes con sus cantidades.
6. Enviar el formulario.
7. Verificar el mensaje de confirmación.
8. Consultar las tablas `formula` y `detalleformula` en MySQL.

**Resultado obtenido:** El sistema mostró el mensaje de registro exitoso. Posteriormente, se comprobó en MySQL que la fórmula quedó almacenada y que sus tres detalles también fueron registrados.

**Estado:** Ejecutada satisfactoriamente.

## 4. Resultados de las pruebas adicionales

| Código | Prueba realizada | Resultado obtenido | Estado |
|---|---|---|---|
| PA-01 | Enviar el formulario sin nombre de fórmula. | El navegador muestra el mensaje «Completa el campo» e impide continuar. | Aprobada |
| PA-02 | Ingresar una cantidad negativa (-5). | El sistema muestra un mensaje indicando que la cantidad debe ser mayor que cero. | Aprobada |
| PA-03 | Intentar ingresar letras (abc) en el campo de cantidad. | El campo no permite ingresar letras. | Aprobada |
| PA-04 | Registrar una fórmula con datos válidos. | La fórmula y sus tres detalles quedaron almacenados en MySQL. | Aprobada |

## 5. Evidencias

Las pruebas se respaldan mediante las siguientes capturas de pantalla:

- Prueba_PA01_Campo_Vacio.png
- Prueba_PA02_Cantidad_Negativa.png
- Prueba_PA03_Cantidad_Texto.png

La prueba de registro exitoso también se respalda con la captura del formulario, el mensaje de confirmación y las consultas realizadas en MySQL Workbench.

## 6. Conclusión

Las pruebas realizadas permitieron comprobar que el módulo cuenta con validaciones para evitar el registro de información incorrecta y que puede almacenar correctamente una fórmula con sus respectivos ingredientes en MySQL.