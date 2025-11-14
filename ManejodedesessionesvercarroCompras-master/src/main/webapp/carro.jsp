<%@ page import="models.DetalleCarro" %>
<%@ page import="models.ItemCarro" %>
<%@ page import="java.text.NumberFormat" %>
<%@ page import="java.util.Locale" %>

<%
    DetalleCarro detalleCarro = (DetalleCarro) session.getAttribute("carro");
    NumberFormat formatter = NumberFormat.getCurrencyInstance(Locale.US);
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Carro de Compras</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/estilo.css">
</head>
<body>
<h1>Carro de Compras</h1>

<% if (detalleCarro == null || detalleCarro.getItems().isEmpty()) { %>
<p>Lo sentimos, no hay productos en el carro de compras!</p>
<% } else { %>
<table border="1">
    <tr>
        <th>Id Producto</th>
        <th>Nombre</th>
        <th>Precio</th>
        <th>Cantidad</th>
        <th>Subtotal</th>
    </tr>
    <% for (ItemCarro item : detalleCarro.getItems()) { %>
    <tr>
        <td><%= item.getProducto().getId() %></td>
        <td><%= item.getProducto().getNombre() %></td>
        <td><%= formatter.format(item.getProducto().getPrecio()) %></td>
        <td><%= item.getCantidad() %></td>
        <td><%= formatter.format(item.getProducto().getPrecio() * item.getCantidad()) %></td>
    </tr>
    <% } %>
    <tr>
        <td colspan="4" style="text-align: right;"><b>Total:</b></td>
        <td><b><%= formatter.format(detalleCarro.getTotal()) %></b></td>
    </tr>
</table>

<!-- Botón sencillo para descargar factura -->
<form action="<%= request.getContextPath() %>/factura-pdf" method="get">
    <button type="submit">Descargar Factura PDF</button>
</form>
<% } %>

<p><a href="<%= request.getContextPath() %>/productos.html">SEGUIR COMPRANDO</a></p>
<p><a href="<%= request.getContextPath() %>/index.html">Volver al Inicio</a></p>

</body>
</html>