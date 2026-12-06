# Pruebas unitarias del módulo de registro de fórmulas

## 1. Objetivo

Comprobar mediante una prueba unitaria que la clase Formula permita crear un objeto con sus datos correctamente y que estos puedan consultarse mediante sus métodos correspondientes.

## 2. Herramienta utilizada

Para realizar la prueba se utilizó JUnit 5, una herramienta que permite ejecutar pruebas unitarias en proyectos Java.

## 3. Clase evaluada

**Clase:** Formula.java  
**Paquete:** com.perfumeria.modelo

Se verificaron los siguientes datos:

- Identificador de la fórmula.
- Nombre de la fórmula.
- Versión.
- Fecha de creación.
- Observaciones.
- Identificador del perfume.

## 4. Caso de prueba

**Nombre:** debeCrearFormulaConDatosCorrectos.

**Procedimiento:**

1. Crear un objeto de la clase Formula con datos de prueba.
2. Consultar cada dato mediante sus métodos getter.
3. Comparar los valores obtenidos con los valores esperados mediante instrucciones assertEquals.

## 5. Resultado obtenido

La prueba se ejecutó correctamente mediante Maven.

**Resultado:**

- Pruebas ejecutadas: 1.
- Fallos: 0.
- Errores: 0.
- Pruebas omitidas: 0.

Esto demuestra que el objeto Formula se crea correctamente y que sus métodos getter devuelven los valores esperados.

## 6. Evidencia

El informe generado por Maven se encuentra en:

`Pruebas_Unitarias/Resultado_FormulaTest.txt`

Este archivo contiene el resultado de la ejecución de la prueba unitaria.