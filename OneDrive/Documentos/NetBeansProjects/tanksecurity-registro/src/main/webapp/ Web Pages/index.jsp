<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>TankSecurity - Registro de Vehículos</title>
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
        .container {
            max-width: 600px;
            margin: 0 auto;
            background: #16213e;
            padding: 40px;
            border-radius: 15px;
            box-shadow: 0 0 20px rgba(0,0,0,0.5);
            text-align: center;
        }
        h1 {
            color: #ff4757;
            font-size: 36px;
            margin-bottom: 10px;
        }
        h2 {
            color: #ff4757;
            font-size: 24px;
            margin-bottom: 30px;
        }
        .menu {
            display: flex;
            flex-direction: column;
            gap: 15px;
            margin-top: 30px;
        }
        .btn {
            padding: 15px 30px;
            background: #ff4757;
            color: white;
            text-decoration: none;
            border-radius: 8px;
            font-size: 18px;
            transition: background 0.3s;
            border: none;
            cursor: pointer;
        }
        .btn:hover {
            background: #ff6b81;
        }
        .footer {
            margin-top: 30px;
            color: #888;
            font-size: 14px;
        }
    </style>
</head>
<body>
    <div class="container">
        <h1>🛡️ TANKSECURITY</h1>
        <h2>Registro de Vehículos Blindados</h2>
        
        <div class="menu">
            <a href="registro" class="btn">➕ Registrar Nuevo Vehículo</a>
            <a href="#" class="btn" onclick="alert('Módulo en desarrollo')">📋 Listar Vehículos</a>
            <a href="#" class="btn" onclick="alert('Módulo en desarrollo')">🔍 Buscar Vehículo</a>
        </div>
        
        <div class="footer">
            <p>Sistema de Protección de Vehículos de Valores</p>
        </div>
    </div>
</body>
</html>