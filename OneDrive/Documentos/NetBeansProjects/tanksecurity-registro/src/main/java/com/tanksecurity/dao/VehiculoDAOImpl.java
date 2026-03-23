package com.tanksecurity.dao;

import com.tanksecurity.model.Vehiculo;
import com.tanksecurity.database.ConexionDatabase;
import java.sql.*;

public class VehiculoDAOImpl implements VehiculoDAO {
    
    private final ConexionDatabase conexionDatabase;
    
    public VehiculoDAOImpl() {
        this.conexionDatabase = ConexionDatabase.obtenerInstancia();
    }
    
    @Override
    public Vehiculo insertar(Vehiculo vehiculo) {
        String sql = "INSERT INTO vehiculos (placa, modelo, nivel_blindaje, capacidad_valores, " +
                     "estado_vehiculo, nivel_combustible) VALUES (?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = conexionDatabase.getConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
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
            }
            return vehiculo;
            
        } catch (SQLException e) {
            System.err.println("❌ Error al insertar: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
    
    @Override
    public Vehiculo obtenerPorPlaca(String placa) {
        String sql = "SELECT * FROM vehiculos WHERE placa = ?";
        
        try (Connection conn = conexionDatabase.getConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, placa.toUpperCase());
            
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
            e.printStackTrace();
            return null;
        }
    }
}