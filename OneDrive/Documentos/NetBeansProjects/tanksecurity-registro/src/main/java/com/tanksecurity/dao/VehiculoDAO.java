package com.tanksecurity.dao;

import com.tanksecurity.model.Vehiculo;

public interface VehiculoDAO {
    Vehiculo insertar(Vehiculo vehiculo);
    Vehiculo obtenerPorPlaca(String placa);
}