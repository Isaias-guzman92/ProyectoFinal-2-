package com.carrito.controller;

import com.carrito_compras.model.Producto;
import com.carrito_compras.service.ProductoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class HomeController {

    private final ProductoServlet productoService;

    // Inyección de dependencia mediante el constructor
    public HomeController(ProductoServlet productoService) {
        this.productoService = productoService;
    }

    /**
     * Muestra la página principal de la tienda en línea
     */
    @GetMapping("/") // Ruta principal
    public String index(Model model) {
        // Obtener todos los productos desde el servicio
        List<Producto> productos = productoService.listarProductos();

        // Agregar los productos al modelo para la vista
        model.addAttribute("productos", productos);

        // Retorna la vista Thymeleaf "Home/index.html" (templates/Home/index.html)
        return "Home/index";
    }
}
