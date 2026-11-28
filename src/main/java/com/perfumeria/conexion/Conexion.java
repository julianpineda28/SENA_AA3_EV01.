package com.perfumeria.conexion;

import java.util.Properties;
import java.sql.Connection;

import java.sql.SQLException;

public class Conexion {

    private static final String URL =
            "jdbc:mysql://localhost:3306/perfumeria_db";

    private static final String USUARIO = "perfumeria_app";

    private static final String CONTRASENA = "JulianPineda0828";

  public static Connection conectar() throws SQLException {

    Properties propiedades = new Properties();

    propiedades.setProperty("user", USUARIO);
    propiedades.setProperty("password", CONTRASENA);

    com.mysql.cj.jdbc.Driver driver =
            new com.mysql.cj.jdbc.Driver();

    return driver.connect(URL, propiedades);
}
}