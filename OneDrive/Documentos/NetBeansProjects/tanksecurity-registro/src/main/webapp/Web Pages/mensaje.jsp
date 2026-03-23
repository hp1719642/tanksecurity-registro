<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Mensaje - TankSecurity</title>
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
        .message-container {
            max-width: 500px;
            background: #16213e;
            padding: 40px;
            border-radius: 15px;
            box-shadow: 0 0 20px rgba(0,0,0,0.5);
            text-align: center;
        }
        .success {
            color: #2ecc71;
            font-size: 28px;
            margin-bottom: 20px;
            padding: 20px;
            border: 2px solid #2ecc71;
            border-radius: 10px;
        }
        .error {
            color: #e74c3c;
            font-size: 28px;
            margin-bottom: 20px;
            padding: 20px;
            border: 2px solid #e74c3c;
            border-radius: 10px;
        }
        .btn {
            display: inline-block;
            margin-top: 20px;
            padding: 12px 30px;
            background: #ff4757;
            color: white;
            text-decoration: none;
            border-radius: 5px;
            font-size: 16px;
            transition: background 0.3s;
        }
        .btn:hover {
            background: #ff6b81;
        }
        .btn-secondary {
            background: #3498db;
            margin-left: 10px;
        }
        .btn-secondary:hover {
            background: #5dade2;
        }
    </style>
</head>
<body>
    <%
        String mensaje = (String) request.getAttribute("mensaje");
        String tipo = (String) request.getAttribute("tipoMensaje");
        
        if (mensaje == null) {
            response.sendRedirect("index.jsp");
            return;
        }
    %>
    
    <div class="message-container">
        <div class="<%= tipo %>">
            <%= mensaje %>
        </div>
        
        <div>
            <a href="registro" class="btn">➕ Registrar otro</a>
            <a href="index.jsp" class="btn btn-secondary">🏠 Inicio</a>
        </div>
    </div>
</body>
</html>