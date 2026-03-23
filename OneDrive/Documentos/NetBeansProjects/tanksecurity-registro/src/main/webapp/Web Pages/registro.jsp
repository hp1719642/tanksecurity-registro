<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Registrar Vehículo - TankSecurity</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #1a1a2e;
            color: white;
            padding: 20px;
            display: flex;
            justify-content: center;
            align-items: center;
            min-height: 100vh;
            margin: 0;
        }
        .form-container {
            max-width: 500px;
            width: 100%;
            background: #16213e;
            padding: 30px;
            border-radius: 15px;
            box-shadow: 0 0 20px rgba(0,0,0,0.5);
        }
        h1 {
            color: #ff4757;
            text-align: center;
            margin-bottom: 30px;
        }
        label {
            display: block;
            margin: 15px 0 5px;
            color: #ddd;
        }
        input, select {
            width: 100%;
            padding: 12px;
            border: 1px solid #0f3460;
            background: #1a1a2e;
            color: white;
            border-radius: 5px;
            font-size: 16px;
            box-sizing: border-box;
        }
        input:focus, select:focus {
            outline: none;
            border-color: #ff4757;
        }
        button {
            width: 100%;
            padding: 15px;
            background: #ff4757;
            color: white;
            border: none;
            border-radius: 5px;
            font-size: 18px;
            font-weight: bold;
            cursor: pointer;
            margin-top: 25px;
            transition: background 0.3s;
        }
        button:hover {
            background: #ff6b81;
        }
        .back-link {
            text-align: center;
            margin-top: 20px;
        }
        .back-link a {
            color: #ff4757;
            text-decoration: none;
        }
        .back-link a:hover {
            text-decoration: underline;
        }
    </style>
</head>
<body>
    <div class="form-container">
        <h1>➕ Registrar Nuevo Vehículo</h1>
        
        <!-- FORMULARIO: usa POST para enviar datos al servlet -->
        <form action="registro" method="post">
            <label>Placa:</label>
            <input type="text" name="placa" required 
                   placeholder="Ej: ABC-123" maxlength="20">
            
            <label>Modelo:</label>
            <input type="text" name="modelo" required 
                   placeholder="Ej: Toyota Hilux" maxlength="50">
            
            <label>Nivel de Blindaje:</label>
            <select name="nivelBlindaje" required>
                <option value="">Seleccione...</option>
                <option value="NIVEL_I">Nivel I</option>
                <option value="NIVEL_II">Nivel II</option>
                <option value="NIVEL_III">Nivel III</option>
                <option value="NIVEL_IV">Nivel IV</option>
                <option value="NIVEL_V">Nivel V</option>
            </select>
            
            <label>Capacidad de Valores ($):</label>
            <input type="number" name="capacidadValores" required 
                   min="0" step="0.01" placeholder="Ej: 500000.00">
            
            <label>Estado Inicial:</label>
            <select name="estadoVehiculo" required>
                <option value="DISPONIBLE">DISPONIBLE</option>
                <option value="EN_RUTA">EN_RUTA</option>
                <option value="MANTENIMIENTO">MANTENIMIENTO</option>
                <option value="ALERTA">ALERTA</option>
            </select>
            
            <label>Nivel de Combustible (0-100):</label>
            <input type="number" name="nivelCombustible" required 
                   min="0" max="100" value="100">
            
            <button type="submit">Registrar Vehículo</button>
        </form>
        
        <div class="back-link">
            <a href="index.jsp">← Volver al inicio</a>
        </div>
    </div>
</body>
</html>