<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.carrito.model.Producto" %>
<html>
<head>
    <title>Productos</title>
    <!-- Ruta al CSS en static -->
    <link rel="stylesheet" type="text/css" href="../static/css/estilo.css">
    <!-- Scripts JS -->
    <script src="../static/js/home.js"></script>
    <script src="../static/js/shopping-cart.js"></script>
</head>
<body>
<h1>Lista de Productos</h1>
<table border="1">
    <tr>
        <th>ID</th>
        <th>Nombre</th>
        <th>Precio</th>
        <th>Cantidad</th>
        <th>Imagen</th>
    </tr>
    <%
        List<Producto> productos = (List<Producto>) request.getAttribute("productos");
        if (productos != null) {
            for (Producto p : productos) {
    %>
    <tr>
        <td><%= p.getIdProducto() %></td>
        <td><%= p.getNombre() %></td>
        <td><%= p.getPrecio() %></td>
        <td><%= p.getCantidad() %></td>
        <!-- Suponiendo que la imagen se llama igual que el producto y está en static/imagenes/productos/ -->
        <td><img src="../static/imagenes/productos/<%= p.getNombre() %>.jpg" width="50"/></td>
    </tr>
    <%
            }
        }
    %>
</table>
</body>
</html>
