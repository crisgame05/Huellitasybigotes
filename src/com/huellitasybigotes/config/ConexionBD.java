package com.huellitasybigotes.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {
    private static final String URL_BD = "jdbc:mysql://localhost:3306/bd_huellitas_bigotes?useSSL=false&serverTimezone=UTC";
    private static final String USUARIO_BD = "root";
    private static final String CLAVE_BD = "";

    public static Connection obtenerConexion() {
        Connection conexion = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conexion = DriverManager.getConnection(URL_BD, USUARIO_BD, CLAVE_BD);
        } catch (ClassNotFoundException e) {
            System.err.println("Error: No se encontró el driver JDBC de MySQL. " + e.getMessage());
        } catch (SQLException e) {
            System.err.println("Error al conectar con la base de datos Huellitas y Bigotes: " + e.getMessage());
        }
        return conexion;
    }
}
