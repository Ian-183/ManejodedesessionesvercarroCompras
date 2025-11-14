/*
 * Clase LogoutServlet
 * Autores: Erick Sanguña, Ian Morales, Jesús Viera
 * Fecha: 13/11/2025
 *
 * Descripción: Servlet que cierra la sesión del usuario invalidando la sesión activa.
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
import java.util.Optional;

@WebServlet("/logout")
public class LogoutServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        LoginServices auth = new LoginServiceSessionImpl(); // Servicio para obtener la sesión
        Optional<String> username = auth.getUsername(req); // Verifica si hay usuario logueado

        if (username.isPresent()) {
            HttpSession session = req.getSession();
            session.invalidate(); // Cierra la sesión eliminando datos almacenados
        }

        resp.sendRedirect(req.getContextPath() + "/login.html"); // Redirige al login
    }
}
