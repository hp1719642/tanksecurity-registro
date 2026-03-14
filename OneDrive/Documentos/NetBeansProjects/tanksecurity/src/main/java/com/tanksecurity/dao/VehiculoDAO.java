/*
 * Archivo: VehiculoDAO.java
 * Proyecto: TankSecurity
 * Paquete: com.tanksecurity.dao
 */

package com.tanksecurity.dao;

import com.tanksecurity.model.Vehiculo;
import java.util.List;

/**
 * Interfaz DAO para la entidad Vehiculo
 * Define el contrato de las operaciones CRUD
 * @author Hector
 */
public interface VehiculoDAO {
    
    // CREATE - Insertar
    Vehiculo insertar(Vehiculo vehiculo);
    
    // READ - Consultar
    Vehiculo obtenerPorId(int id);
    List<Vehiculo> obtenerTodos();
    List<Vehiculo> obtenerPorEstado(String estado);
    
    // UPDATE - Actualizar
    boolean actualizar(Vehiculo vehiculo);
    
    // DELETE - Eliminar
    boolean eliminar(int id);
    
    // OTROS
    int contarVehiculos();
}