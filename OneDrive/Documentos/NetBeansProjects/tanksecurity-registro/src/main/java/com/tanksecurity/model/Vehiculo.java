package com.tanksecurity.model;

/**
 * Modelo que representa un vehículo blindado
 */
public class Vehiculo {
    
    private int id;
    private String placa;
    private String modelo;
    private String nivelBlindaje;
    private double capacidadValores;
    private String estadoVehiculo;
    private int nivelCombustible;
    
    // Constructor vacío
    public Vehiculo() {
        this.estadoVehiculo = "DISPONIBLE";
        this.nivelCombustible = 100;
    }
    
    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public String getPlaca() { return placa; }
    public void setPlaca(String placa) { 
        this.placa = placa.toUpperCase().trim(); 
    }
    
    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }
    
    public String getNivelBlindaje() { return nivelBlindaje; }
    public void setNivelBlindaje(String nivelBlindaje) { 
        this.nivelBlindaje = nivelBlindaje; 
    }
    
    public double getCapacidadValores() { return capacidadValores; }
    public void setCapacidadValores(double capacidadValores) { 
        this.capacidadValores = capacidadValores; 
    }
    
    public String getEstadoVehiculo() { return estadoVehiculo; }
    public void setEstadoVehiculo(String estadoVehiculo) { 
        this.estadoVehiculo = estadoVehiculo; 
    }
    
    public int getNivelCombustible() { return nivelCombustible; }
    public void setNivelCombustible(int nivelCombustible) { 
        this.nivelCombustible = nivelCombustible; 
    }
}