/*
 * Clase ProductoServlet
 * Autores: Erick Sanguña, Ian Morales, Jesús Viera
 * Fecha: 13/11/2025
 *
 * Descripción: Servlet que muestra el listado de productos y permite agregar
 *              artículos al carrito si el usuario ha iniciado sesión.
 */

package controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import models.Producto;
import services.LoginServiceSessionImpl;
import services.LoginServices;
import services.ProductoService;
import services.ProductoServiceImpl;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import java.util.Optional;

@WebServlet({"/productos.html", "/productos"})
public class ProductoServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        ProductoService service = new ProductoServiceImpl(); // Servicio para obtener productos
        List<Producto> productos = service.listar(); // Lista de productos desde la base o servicio

        LoginServices auth = new LoginServiceSessionImpl(); // Maneja la sesión del usuario
        Optional<String> usernameOptional = auth.getUsername(req); // Verifica usuario logueado

        resp.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = resp.getWriter()) {

            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("  <meta charset=\"UTF-8\">");
            out.println("  <title>Listado de Productos</title>");
            out.println("  <link rel=\"stylesheet\" href=\"" + req.getContextPath() + "/estilo.css\">");
            out.println("</head>");
            out.println("<body>");
            out.println("  <h1>Listado de Productos</h1>");

            // Saludo al usuario si ha iniciado sesión
            if (usernameOptional.isPresent()) {
                out.println("<div style=\"color: blue;\">Hola " + usernameOptional.get() + ", Bienvenido!</div>");
            }

            out.println("<table>");
            out.println("  <tr>");
            out.println("    <th>id</th>");
            out.println("    <th>nombre</th>");
            out.println("    <th>tipo</th>");

            // Si el usuario está autenticado, se muestran más columnas
            if (usernameOptional.isPresent()) {
                out.println("    <th>precio</th>");
                out.println("    <th>opciones</th>");
            }

            out.println("  </tr>");

            // Recorre y muestra todos los productos
            productos.forEach(p -> {
                out.println("  <tr>");
                out.println("    <td>" + p.getId() + "</td>");
                out.println("    <td>" + p.getNombre() + "</td>");
                out.println("    <td>" + p.getCategoria() + "</td>");

                // Si el usuario inició sesión, puede ver el precio y agregar al carro
                if (usernameOptional.isPresent()) {
                    out.println("    <td>" + p.getPrecio() + "</td>");
                    out.println("    <td><a href=\""
                            + req.getContextPath()
                            + "/agregar-carro?id=" + p.getId()
                            + "\">Agregar Producto al carro</a></td>");
                }

                out.println("  </tr>");
            });

            out.println("</table>");
            out.println("</body>");
            out.println("</html>");
        }
    }
}