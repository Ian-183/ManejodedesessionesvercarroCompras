/*
 * Clase AgregarCarroServlet
 * Autores: Erick Sanguña, Ian Morales, Jesús Viera
 * Fecha: 13/11/2025
 *
 * Descripción: Servlet que agrega un producto al carrito y lo almacena en la sesión.
 */

package controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import models.DetalleCarro;
import models.ItemCarro;
import models.Producto;
import services.ProductoService;
import services.ProductoServiceImpl;

import java.io.IOException;
import java.util.Optional;

@WebServlet("/agregar-carro")
public class AgregarCarroServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Long id = Long.parseLong(req.getParameter("id")); // Obtiene el ID del producto desde la URL
        ProductoService service = new ProductoServiceImpl(); // Servicio para obtener productos
        Optional<Producto> producto = service.porId(id); // Busca el producto por ID

        if (producto.isPresent()) {
            ItemCarro item = new ItemCarro(1, producto.get()); // Crea un ítem con 1 unidad del producto

            HttpSession session = req.getSession();
            DetalleCarro detalleCarro;

            if (session.getAttribute("carro") == null) {
                detalleCarro = new DetalleCarro(); // Si no existe carro en sesión, lo crea
                session.setAttribute("carro", detalleCarro);
            } else {
                detalleCarro = (DetalleCarro) session.getAttribute("carro"); // Recupera el carro actual
            }

            detalleCarro.addItemCarro(item); // Agrega el ítem al carrito
        }

        resp.sendRedirect(req.getContextPath() + "/ver-carro"); // Redirige para mostrar el carrito actualizado
    }
}
