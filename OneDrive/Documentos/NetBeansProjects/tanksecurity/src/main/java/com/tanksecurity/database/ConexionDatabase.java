package com.tanksecurity.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionDatabase {
    
    // ⚠️ CONFIGURACIÓN PARA TU BASE DE DATOS
    private static final String HOST = "localhost";
    private static final int PUERTO = 3307;  // Cambia según XAMPP (3306, 3307 o 3308)
    private static final String BASE_DATOS = "proteccion_vehiculos_valores";  // ✅ CAMBIADO
    private static final String USUARIO = "root";
    private static final String CONTRASENA = "";  // Vacío en XAMPP por defecto
    
    private static final String URL = String.format(
        "jdbc:mysql://%s:%d/%s?useSSL=false&serverTimezone=UTC",
        HOST, PUERTO, BASE_DATOS
    );
    
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";
    
    private static ConexionDatabase instancia;
    private Connection conexion;
    
    private ConexionDatabase() {
        try {
            Class.forName(DRIVER);
            System.out.println("✅ Driver MySQL cargado");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("❌ Driver no encontrado", e);
        }
    }
    
    public static synchronized ConexionDatabase obtenerInstancia() {
        if (instancia == null) {
            instancia = new ConexionDatabase();
        }
        return instancia;
    }
    
    public static Connection obtenerConexion() throws SQLException {
        return obtenerInstancia().getConexion();
    }
    
    public Connection getConexion() throws SQLException {
        if (conexion == null || conexion.isClosed()) {
            System.out.println("🔄 Conectando a MySQL en puerto " + PUERTO + "...");
            System.out.println("📁 Base de datos: " + BASE_DATOS);
            conexion = DriverManager.getConnection(URL, USUARIO, CONTRASENA);
            System.out.println("✅ Conectado exitosamente");
        }
        return conexion;
    }
    
    public void cerrarConexion() {
        if (conexion != null) {
            try {
                conexion.close();
                System.out.println("🔒 Conexión cerrada");
            } catch (SQLException e) {
                System.err.println("⚠️ Error al cerrar: " + e.getMessage());
            }
        }
    }
}