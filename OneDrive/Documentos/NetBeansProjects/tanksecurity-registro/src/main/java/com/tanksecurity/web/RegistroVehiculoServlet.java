package com.tanksecurity.web;

import com.tanksecurity.dao.VehiculoDAO;
import com.tanksecurity.dao.VehiculoDAOImpl;
import com.tanksecurity.model.Vehiculo;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet para el registro de vehículos
 * GET: Muestra el formulario de registro
 * POST: Procesa el formulario y guarda en BD
 */
@WebServlet(name = "RegistroVehiculoServlet", urlPatterns = {"/registro"})
public class RegistroVehiculoServlet extends HttpServlet {
    
    private VehiculoDAO vehiculoDAO;
    
    @Override
    public void init() throws ServletException {
        vehiculoDAO = new VehiculoDAOImpl();
    }

    /**
     * GET - Muestra el formulario de registro
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Redirigir al formulario JSP
        request.getRequestDispatcher("/registro.jsp").forward(request, response);
    }

    /**
     * POST - Procesa el registro del vehículo
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        try {
            // 1. Obtener parámetros del formulario
            String placa = request.getParameter("placa");
            String modelo = request.getParameter("modelo");
            String nivelBlindaje = request.getParameter("nivelBlindaje");
            double capacidad = Double.parseDouble(request.getParameter("capacidadValores"));
            String estado = request.getParameter("estadoVehiculo");
            int combustible = Integer.parseInt(request.getParameter("nivelCombustible"));
            
            // 2. Verificar si la placa ya existe
            Vehiculo existente = vehiculoDAO.obtenerPorPlaca(placa);
            
            if (existente != null) {
                request.setAttribute("mensaje", "❌ La placa " + placa + " ya está registrada");
                request.setAttribute("tipoMensaje", "error");
                request.getRequestDispatcher("/mensaje.jsp").forward(request, response);
                return;
            }
            
            // 3. Crear objeto Vehiculo
            Vehiculo vehiculo = new Vehiculo();
            vehiculo.setPlaca(placa);
            vehiculo.setModelo(modelo);
            vehiculo.setNivelBlindaje(nivelBlindaje);
            vehiculo.setCapacidadValores(capacidad);
            vehiculo.setEstadoVehiculo(estado);
            vehiculo.setNivelCombustible(combustible);
            
            // 4. Guardar en base de datos
            Vehiculo resultado = vehiculoDAO.insertar(vehiculo);
            
            // 5. Preparar mensaje para el usuario
            if (resultado != null) {
                request.setAttribute("mensaje", "✅ Vehículo registrado exitosamente con ID: " + resultado.getId());
                request.setAttribute("tipoMensaje", "success");
            } else {
                request.setAttribute("mensaje", "❌ Error al registrar el vehículo");
                request.setAttribute("tipoMensaje", "error");
            }
            
        } catch (NumberFormatException e) {
            request.setAttribute("mensaje", "❌ Error: Los valores numéricos no son válidos");
            request.setAttribute("tipoMensaje", "error");
        } catch (Exception e) {
            request.setAttribute("mensaje", "❌ Error: " + e.getMessage());
            request.setAttribute("tipoMensaje", "error");
        }
        
        // 6. Redirigir a página de mensaje
        request.getRequestDispatcher("/mensaje.jsp").forward(request, response);
    }

    @Override
    public String getServletInfo() {
        return "Servlet para registro de vehículos en TankSecurity";
    }
}