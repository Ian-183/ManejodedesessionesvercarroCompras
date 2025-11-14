/*
 * Clase LoginServlet
 * Autores: Erick Sanguña, Ian Morales, Jesús Viera
 * Fecha: 13/11/2025
 *
 * Descripción: Servlet que gestiona el inicio de sesión, valida credenciales
 *              y mantiene la sesión activa del usuario.
 */

package controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import services.LoginServiceSessionImpl;
import services.LoginServices;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Optional;

@WebServlet({"/login.html", "/login"})
public class LoginServlet extends HttpServlet {
    private final static String USERNAME = "admin"; // Usuario válido
    private final static String PASSWORD = "12345"; // Contraseña válida

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        LoginServices auth = new LoginServiceSessionImpl(); // Servicio para gestionar sesión
        Optional<String> usernameOptional = auth.getUsername(req); // Verifica si ya hay sesión activa

        if (usernameOptional.isPresent()) {
            resp.setContentType("text/html;charset=UTF-8");
            try (PrintWriter out = resp.getWriter()) {
                out.println("<!DOCTYPE html>");
                out.println("<html>");
                out.println("<head><meta charset='UTF-8'><title>Hola " + usernameOptional.get() + "</title></head>");
                out.println("<body>");
                out.println("<h1>Hola " + usernameOptional.get() + ", has iniciado sesión con éxito!</h1>");
                out.println("<p><a href='" + req.getContextPath() + "/index.html'>Volver</a></p>");
                out.println("<p><a href='" + req.getContextPath() + "/logout'>Cerrar sesión</a></p>");
                out.println("</body></html>");
            }
        } else {
            getServletContext().getRequestDispatcher("/login.jsp").forward(req, resp); // Muestra formulario si no hay sesión
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = req.getParameter("username"); // Usuario ingresado
        String password = req.getParameter("password"); // Contraseña ingresada

        if (USERNAME.equals(username) && PASSWORD.equals(password)) {
            HttpSession session = req.getSession(); // Crea sesión
            session.setAttribute("username", username); // Guarda usuario autenticado
            resp.sendRedirect(req.getContextPath() + "/login.html"); // Redirige a página autenticada
        } else {
            resp.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Usuario o contraseña incorrectos"); // Error si falla la autenticación
        }
    }
}
