/*
 * Archivo: VehiculoDAOImpl.java
 * Proyecto: TankSecurity
 * Paquete: com.tanksecurity.dao
 */

package com.tanksecurity.dao;

import com.tanksecurity.model.Vehiculo;
import com.tanksecurity.database.ConexionDatabase;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementación de VehiculoDAO con JDBC
 * Contiene las 4 operaciones CRUD
 * @author Hector
 */
public class VehiculoDAOImpl implements VehiculoDAO {
    
    private final ConexionDatabase conexionDatabase;
    
    // Constantes SQL (UPPER_SNAKE_CASE)
    private static final String SQL_INSERTAR = 
        "INSERT INTO vehiculos (placa, modelo, nivel_blindaje, capacidad_valores, " +
        "estado_vehiculo, nivel_combustible) VALUES (?, ?, ?, ?, ?, ?)";
    
    private static final String SQL_SELECT_POR_ID = 
        "SELECT * FROM vehiculos WHERE id = ?";
    
    private static final String SQL_SELECT_TODOS = 
        "SELECT * FROM vehiculos ORDER BY id";
    
    private static final String SQL_SELECT_POR_ESTADO = 
        "SELECT * FROM vehiculos WHERE estado_vehiculo = ?";
    
    private static final String SQL_ACTUALIZAR = 
        "UPDATE vehiculos SET placa = ?, modelo = ?, nivel_blindaje = ?, " +
        "capacidad_valores = ?, estado_vehiculo = ?, nivel_combustible = ? WHERE id = ?";
    
    private static final String SQL_ELIMINAR = 
        "DELETE FROM vehiculos WHERE id = ?";
    
    private static final String SQL_CONTAR = 
        "SELECT COUNT(*) FROM vehiculos";
    
    public VehiculoDAOImpl() {
        this.conexionDatabase = ConexionDatabase.obtenerInstancia();
    }
    
    // ===== 1. INSERTAR (CREATE) =====
    @Override
    public Vehiculo insertar(Vehiculo vehiculo) {
        try (Connection conn = conexionDatabase.getConexion();
             PreparedStatement pstmt = conn.prepareStatement(SQL_INSERTAR, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setString(1, vehiculo.getPlaca());
            pstmt.setString(2, vehiculo.getModelo());
            pstmt.setString(3, vehiculo.getNivelBlindaje());
            pstmt.setDouble(4, vehiculo.getCapacidadValores());
            pstmt.setString(5, vehiculo.getEstadoVehiculo());
            pstmt.setInt(6, vehiculo.getNivelCombustible());
            
            int filas = pstmt.executeUpdate();
            
            if (filas > 0) {
                try (ResultSet rs = pstmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        vehiculo.setId(rs.getInt(1));
                    }
                }
                System.out.println("✅ Vehículo insertado: " + vehiculo.getPlaca());
            }
            return vehiculo;
            
        } catch (SQLException e) {
            System.err.println("❌ Error al insertar: " + e.getMessage());
            return null;
        }
    }
    
    // ===== 2. CONSULTAR POR ID (READ) =====
    @Override
    public Vehiculo obtenerPorId(int id) {
        try (Connection conn = conexionDatabase.getConexion();
             PreparedStatement pstmt = conn.prepareStatement(SQL_SELECT_POR_ID)) {
            
            pstmt.setInt(1, id);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Vehiculo v = new Vehiculo();
                    v.setId(rs.getInt("id"));
                    v.setPlaca(rs.getString("placa"));
                    v.setModelo(rs.getString("modelo"));
                    v.setNivelBlindaje(rs.getString("nivel_blindaje"));
                    v.setCapacidadValores(rs.getDouble("capacidad_valores"));
                    v.setEstadoVehiculo(rs.getString("estado_vehiculo"));
                    v.setNivelCombustible(rs.getInt("nivel_combustible"));
                    return v;
                }
            }
            return null;
            
        } catch (SQLException e) {
            System.err.println("❌ Error al buscar: " + e.getMessage());
            return null;
        }
    }
    
    // ===== 3. CONSULTAR TODOS (READ) =====
    @Override
    public List<Vehiculo> obtenerTodos() {
        List<Vehiculo> vehiculos = new ArrayList<>();
        
        try (Connection conn = conexionDatabase.getConexion();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(SQL_SELECT_TODOS)) {
            
            while (rs.next()) {
                Vehiculo v = new Vehiculo();
                v.setId(rs.getInt("id"));
                v.setPlaca(rs.getString("placa"));
                v.setModelo(rs.getString("modelo"));
                v.setNivelBlindaje(rs.getString("nivel_blindaje"));
                v.setCapacidadValores(rs.getDouble("capacidad_valores"));
                v.setEstadoVehiculo(rs.getString("estado_vehiculo"));
                v.setNivelCombustible(rs.getInt("nivel_combustible"));
                vehiculos.add(v);
            }
            
            return vehiculos;
            
        } catch (SQLException e) {
            System.err.println("❌ Error al consultar: " + e.getMessage());
            return vehiculos;
        }
    }
    
    // ===== 4. CONSULTAR POR ESTADO =====
    @Override
    public List<Vehiculo> obtenerPorEstado(String estado) {
        List<Vehiculo> vehiculos = new ArrayList<>();
        
        try (Connection conn = conexionDatabase.getConexion();
             PreparedStatement pstmt = conn.prepareStatement(SQL_SELECT_POR_ESTADO)) {
            
            pstmt.setString(1, estado);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    Vehiculo v = new Vehiculo();
                    v.setId(rs.getInt("id"));
                    v.setPlaca(rs.getString("placa"));
                    v.setModelo(rs.getString("modelo"));
                    v.setEstadoVehiculo(rs.getString("estado_vehiculo"));
                    vehiculos.add(v);
                }
            }
            return vehiculos;
            
        } catch (SQLException e) {
            System.err.println("❌ Error al filtrar: " + e.getMessage());
            return vehiculos;
        }
    }
    
    // ===== 5. ACTUALIZAR (UPDATE) =====
    @Override
    public boolean actualizar(Vehiculo vehiculo) {
        try (Connection conn = conexionDatabase.getConexion();
             PreparedStatement pstmt = conn.prepareStatement(SQL_ACTUALIZAR)) {
            
            pstmt.setString(1, vehiculo.getPlaca());
            pstmt.setString(2, vehiculo.getModelo());
            pstmt.setString(3, vehiculo.getNivelBlindaje());
            pstmt.setDouble(4, vehiculo.getCapacidadValores());
            pstmt.setString(5, vehiculo.getEstadoVehiculo());
            pstmt.setInt(6, vehiculo.getNivelCombustible());
            pstmt.setInt(7, vehiculo.getId());
            
            int filas = pstmt.executeUpdate();
            return filas > 0;
            
        } catch (SQLException e) {
            System.err.println("❌ Error al actualizar: " + e.getMessage());
            return false;
        }
    }
    
    // ===== 6. ELIMINAR (DELETE) =====
    @Override
    public boolean eliminar(int id) {
        try (Connection conn = conexionDatabase.getConexion();
             PreparedStatement pstmt = conn.prepareStatement(SQL_ELIMINAR)) {
            
            pstmt.setInt(1, id);
            
            int filas = pstmt.executeUpdate();
            return filas > 0;
            
        } catch (SQLException e) {
            System.err.println("❌ Error al eliminar: " + e.getMessage());
            return false;
        }
    }
    
    // ===== 7. CONTAR VEHÍCULOS =====
    @Override
    public int contarVehiculos() {
        try (Connection conn = conexionDatabase.getConexion();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(SQL_CONTAR)) {
            
            if (rs.next()) {
                return rs.getInt(1);
            }
            return 0;
            
        } catch (SQLException e) {
            System.err.println("❌ Error al contar: " + e.getMessage());
            return 0;
        }
    }
}