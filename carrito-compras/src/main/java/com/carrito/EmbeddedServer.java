package com.carrito;

import org.eclipse.jetty.server.Server;
import org.eclipse.jetty.servlet.ServletContextHandler;
import org.eclipse.jetty.servlet.ServletHolder;
import com.carrito.controller.ProductoServlet;

public class EmbeddedServer {
    public static void main(String[] args) throws Exception {
        Server server = new Server(8080);

        ServletContextHandler context = new ServletContextHandler(ServletContextHandler.SESSIONS);
        context.setContextPath("/");
        server.setHandler(context);

        context.addServlet(new ServletHolder(new ProductoServlet()), "/productos");

        System.out.println("🚀 Servidor iniciado en http://localhost:8080/productos");
        server.start();
        server.join();
    }
}
