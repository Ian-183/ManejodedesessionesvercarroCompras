<%--
  Created by IntelliJ IDEA.
  User: Usuario
  Date: 13/11/2025
  Time: 10:43 a. m.
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Inicio de Sesión</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/estilo.css">
</head>
<body>
<h1>Inicio de Sesión</h1>

<form action="${pageContext.request.contextPath}/login" method="post">
    <div>
        <label for="username">Usuario:</label>
        <input type="text" id="username" name="username" required>
    </div>
    <br>
    <div>
        <label for="password">Contraseña:</label>
        <input type="password" id="password" name="password" required>
    </div>
    <br>
    <div>
        <input type="submit" value="Entrar">
    </div>
</form>

<p><a href="${pageContext.request.contextPath}/index.html">Volver</a></p>
</body>
</html>
