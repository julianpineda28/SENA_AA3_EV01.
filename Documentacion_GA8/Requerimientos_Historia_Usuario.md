# REQUERIMIENTOS E HISTORIA DE USUARIO

## 1. Nombre del módulo

Registro de fórmulas de perfumes.

## 2. Descripción del módulo

El módulo de registro de fórmulas permite ingresar y almacenar la información de las formulaciones utilizadas en la elaboración de perfumes. El usuario puede registrar el nombre de la fórmula, su versión, la fecha de creación, el perfume asociado, las observaciones y los ingredientes con sus respectivas cantidades.

La información se almacena en una base de datos MySQL para facilitar su organización y consulta.

## 3. Requerimientos funcionales

**RF-01. Registro de fórmulas:** El sistema debe permitir registrar una nueva fórmula de perfume.

**RF-02. Información general:** El sistema debe permitir ingresar el nombre de la fórmula, la versión, la fecha de creación y las observaciones.

**RF-03. Asociación del perfume:** El sistema debe permitir asociar la fórmula con un perfume registrado en el sistema.

**RF-04. Registro de ingredientes:** El sistema debe permitir ingresar los ingredientes de la fórmula y la cantidad correspondiente a cada uno.

**RF-05. Validación de información:** El sistema debe validar los datos recibidos antes de almacenarlos.

**RF-06. Almacenamiento:** El sistema debe guardar la información de la fórmula y sus detalles en la base de datos MySQL.

**RF-07. Respuesta al usuario:** El sistema debe informar si el registro fue exitoso o si ocurrió un error durante el proceso.

## 4. Requerimientos no funcionales

**RNF-01. Tecnología:** El módulo debe estar desarrollado utilizando Java y tecnologías web.

**RNF-02. Base de datos:** La información debe almacenarse en MySQL.

**RNF-03. Conectividad:** La aplicación debe conectarse a la base de datos mediante JDBC.

**RNF-04. Organización:** El código debe estar organizado en paquetes y capas para facilitar su mantenimiento.

**RNF-05. Compatibilidad:** La aplicación debe ejecutarse en un servidor Apache Tomcat compatible con Jakarta Servlet.

**RNF-06. Integridad:** El registro de la fórmula y sus ingredientes debe realizarse manteniendo la integridad de la información.

## 5. Historia de usuario

**Identificador:** HU-01

**Nombre:** Registrar fórmula de perfume.

**Como:** Operario o supervisor encargado del registro de formulaciones.

**Quiero:** Registrar una fórmula de perfume con su información general, versión, fecha de creación, perfume asociado e ingredientes con sus respectivas cantidades.

**Para:** Mantener las formulaciones organizadas y almacenadas digitalmente, facilitando su consulta y seguimiento.

## 6. Criterios de aceptación

1. El sistema debe mostrar un formulario para ingresar los datos de la fórmula.
2. El usuario debe poder ingresar el nombre, versión y fecha de creación.
3. El usuario debe poder seleccionar el perfume asociado.
4. El usuario debe poder ingresar los ingredientes y sus cantidades.
5. El sistema debe validar la información antes de realizar el registro.
6. Las cantidades de los ingredientes deben ser valores numéricos positivos.
7. Si la información es válida, el sistema debe guardar la fórmula y sus detalles en MySQL.
8. Si el registro se realiza correctamente, el sistema debe mostrar un mensaje de confirmación.
9. Si ocurre un error, el sistema debe informar que no fue posible completar el registro.

## 7. Resultado esperado

Contar con un módulo funcional que permita registrar fórmulas de perfumes y almacenar tanto su información general como sus ingredientes en la base de datos MySQL.