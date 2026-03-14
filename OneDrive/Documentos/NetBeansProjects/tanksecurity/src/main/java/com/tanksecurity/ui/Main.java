/*
 * Archivo: Main.java
 * Proyecto: TankSecurity
 * Paquete: com.tanksecurity.ui
 */

package com.tanksecurity.ui;

import com.tanksecurity.dao.VehiculoDAO;
import com.tanksecurity.dao.VehiculoDAOImpl;
import com.tanksecurity.model.Vehiculo;
import java.util.List;
import java.util.Scanner;

/**
 * Clase principal con menú interactivo
 * @author Hector
 */
public class Main {
    
    private static final Scanner scanner = new Scanner(System.in);
    private static final VehiculoDAO vehiculoDAO = new VehiculoDAOImpl();
    
    public static void main(String[] args) {
        mostrarMenu();
    }
    
    private static void mostrarMenu() {
        int opcion;
        
        do {
            System.out.println("\n╔════════════════════════════════════════╗");
            System.out.println("║     🛡️  TANKSECURITY - MENÚ PRINCIPAL  ║");
            System.out.println("╠════════════════════════════════════════╣");
            System.out.println("║ 1. INSERTAR nuevo vehículo             ║");
            System.out.println("║ 2. CONSULTAR todos los vehículos       ║");
            System.out.println("║ 3. CONSULTAR vehículo por ID           ║");
            System.out.println("║ 4. CONSULTAR vehículos por estado      ║");
            System.out.println("║ 5. ACTUALIZAR vehículo                 ║");
            System.out.println("║ 6. ELIMINAR vehículo                   ║");
            System.out.println("║ 7. CONTAR vehículos                    ║");
            System.out.println("║ 0. SALIR                               ║");
            System.out.println("╚════════════════════════════════════════╝");
            System.out.print("Seleccione una opción: ");
            
            opcion = Integer.parseInt(scanner.nextLine());
            
            switch (opcion) {
                case 1: insertar(); break;
                case 2: consultarTodos(); break;
                case 3: consultarPorId(); break;
                case 4: consultarPorEstado(); break;
                case 5: actualizar(); break;
                case 6: eliminar(); break;
                case 7: contar(); break;
                case 0: System.out.println("👋 ¡Hasta luego!"); break;
                default: System.out.println("❌ Opción no válida");
            }
        } while (opcion != 0);
    }
    
    private static void insertar() {
        System.out.println("\n🆕 INSERTAR VEHÍCULO");
        try {
            Vehiculo v = new Vehiculo();
            System.out.print("Placa: "); v.setPlaca(scanner.nextLine());
            System.out.print("Modelo: "); v.setModelo(scanner.nextLine());
            System.out.print("Blindaje: "); v.setNivelBlindaje(scanner.nextLine());
            System.out.print("Capacidad ($): "); v.setCapacidadValores(Double.parseDouble(scanner.nextLine()));
            System.out.print("Estado: "); v.setEstadoVehiculo(scanner.nextLine());
            System.out.print("Combustible (0-100): "); v.setNivelCombustible(Integer.parseInt(scanner.nextLine()));
            
            vehiculoDAO.insertar(v);
        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }
    
    private static void consultarTodos() {
        System.out.println("\n📋 LISTA DE VEHÍCULOS");
        List<Vehiculo> lista = vehiculoDAO.obtenerTodos();
        if (lista.isEmpty()) {
            System.out.println("No hay vehículos registrados");
        } else {
            for (Vehiculo v : lista) {
                System.out.println(v);
            }
        }
    }
    
    private static void consultarPorId() {
        System.out.println("\n🔍 BUSCAR POR ID");
        System.out.print("ID: ");
        int id = Integer.parseInt(scanner.nextLine());
        Vehiculo v = vehiculoDAO.obtenerPorId(id);
        if (v != null) {
            System.out.println(v);
        } else {
            System.out.println("❌ No encontrado");
        }
    }
    
    private static void consultarPorEstado() {
        System.out.println("\n🚦 BUSCAR POR ESTADO");
        System.out.print("Estado: ");
        String estado = scanner.nextLine();
        List<Vehiculo> lista = vehiculoDAO.obtenerPorEstado(estado);
        for (Vehiculo v : lista) {
            System.out.println(v);
        }
    }
    
    private static void actualizar() {
        System.out.println("\n✏️ ACTUALIZAR");
        System.out.print("ID del vehículo: ");
        int id = Integer.parseInt(scanner.nextLine());
        Vehiculo v = vehiculoDAO.obtenerPorId(id);
        if (v == null) {
            System.out.println("❌ No existe");
            return;
        }
        
        System.out.println("Datos actuales: " + v.getEstadoVehiculo());
        System.out.print("Nuevo estado: ");
        v.setEstadoVehiculo(scanner.nextLine());
        
        if (vehiculoDAO.actualizar(v)) {
            System.out.println("✅ Actualizado");
        }
    }
    
    private static void eliminar() {
        System.out.println("\n🗑️ ELIMINAR");
        System.out.print("ID: ");
        int id = Integer.parseInt(scanner.nextLine());
        if (vehiculoDAO.eliminar(id)) {
            System.out.println("✅ Eliminado");
        } else {
            System.out.println("❌ No se pudo eliminar");
        }
    }
    
    private static void contar() {
        int total = vehiculoDAO.contarVehiculos();
        System.out.println("\n📊 Total de vehículos: " + total);
    }
}