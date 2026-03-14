/*
 * Archivo: Vehiculo.java
 * Proyecto: TankSecurity
 * Paquete: com.tanksecurity.model
 */

package com.tanksecurity.model;

/**
 * Clase que representa un vehículo blindado
 * @author Hector
 */
public class Vehiculo {
    
    // ============================================
    // ATRIBUTOS (camelCase - privados)
    // ============================================
    private int id;
    private String placa;
    private String modelo;
    private String nivelBlindaje;
    private double capacidadValores;
    private String estadoVehiculo;
    private int nivelCombustible;
    
    // ============================================
    // CONSTRUCTORES
    // ============================================
    
    public Vehiculo() {
        this.estadoVehiculo = "DISPONIBLE";
        this.nivelCombustible = 100;
    }
    
    public Vehiculo(String placa, String modelo) {
        this.placa = placa;
        this.modelo = modelo;
        this.estadoVehiculo = "DISPONIBLE";
        this.nivelCombustible = 100;
    }
    
    public Vehiculo(int id, String placa, String modelo, String nivelBlindaje,
                    double capacidadValores, String estadoVehiculo, int nivelCombustible) {
        this.id = id;
        this.placa = placa;
        this.modelo = modelo;
        this.nivelBlindaje = nivelBlindaje;
        this.capacidadValores = capacidadValores;
        this.estadoVehiculo = estadoVehiculo;
        this.nivelCombustible = nivelCombustible;
    }
    
    // ============================================
    // GETTERS Y SETTERS (camelCase)
    // ============================================
    
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public String getPlaca() { return placa; }
    public void setPlaca(String placa) { 
        this.placa = placa.toUpperCase().trim(); 
    }
    
    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }
    
    public String getNivelBlindaje() { return nivelBlindaje; }
    public void setNivelBlindaje(String nivelBlindaje) { this.nivelBlindaje = nivelBlindaje; }
    
    public double getCapacidadValores() { return capacidadValores; }
    public void setCapacidadValores(double capacidadValores) { this.capacidadValores = capacidadValores; }
    
    public String getEstadoVehiculo() { return estadoVehiculo; }
    public void setEstadoVehiculo(String estadoVehiculo) { 
        this.estadoVehiculo = estadoVehiculo; 
    }
    
    public int getNivelCombustible() { return nivelCombustible; }
    public void setNivelCombustible(int nivelCombustible) { 
        this.nivelCombustible = nivelCombustible; 
    }
    
    @Override
    public String toString() {
        return String.format("🚗 Vehiculo{id=%d, placa='%s', modelo='%s', estado='%s', combustible=%d%%}",
                id, placa, modelo, estadoVehiculo, nivelCombustible);
    }
}