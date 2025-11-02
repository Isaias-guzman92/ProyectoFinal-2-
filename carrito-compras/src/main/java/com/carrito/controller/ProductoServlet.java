package com.carrito.controller;

import com.carrito.dao.ProductoDAO;
import com.carrito.model.Producto;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

public class ProductoServlet extends HttpServlet {

    private ProductoDAO productoDAO = new ProductoDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // 1️⃣ Obtener la lista de productos desde el DAO
        List<Producto> productos = productoDAO.listar();

        // 2️⃣ Guardar la lista en la request
        request.setAttribute("productos", productos);

        // 3️⃣ Redirigir a la JSP que mostrará los productos
        RequestDispatcher rd = request.getRequestDispatcher("/vistas/productos.jsp");
        rd.forward(request, response);
    }
}
