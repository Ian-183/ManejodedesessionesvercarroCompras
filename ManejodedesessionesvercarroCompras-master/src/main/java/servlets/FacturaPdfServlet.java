/*
 * Clase FacturaPdfServlet
 * Autores: Erick Sanguña, Ian Morales, Jesús Viera
 * Fecha: 13/11/2025
 *
 * Descripción: Servlet que genera una factura en formato PDF utilizando iText.
 *              Obtiene los productos del carrito desde la sesión, crea una tabla
 *              con los detalles de compra y envía el PDF como descarga al usuario.
 */

package servlets;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import models.DetalleCarro;
import models.ItemCarro;

import java.io.IOException;
import java.util.List;

@WebServlet("/factura-pdf")
public class FacturaPdfServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Verifica si existe sesión y si el carrito no está vacío
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("carro") == null) {
            response.sendRedirect("ver-carro"); // Redirige si no hay carrito
            return;
        }

        DetalleCarro detalleCarro = (DetalleCarro) session.getAttribute("carro");
        List<ItemCarro> carro = detalleCarro.getItems(); // Lista de productos del carrito

        response.setContentType("application/pdf");
        response.setHeader("Content-Disposition", "attachment; filename=factura.pdf"); // Descarga automática del PDF

        try {
            Document document = new Document(PageSize.A4); // Formato vertical A4
            PdfWriter.getInstance(document, response.getOutputStream());
            document.open();

            // Título de la factura
            Font tituloFont = new Font(Font.FontFamily.HELVETICA, 20, Font.BOLD);
            Paragraph titulo = new Paragraph("Factura de Compra", tituloFont);
            titulo.setAlignment(Element.ALIGN_CENTER);
            titulo.setSpacingAfter(20);
            document.add(titulo);

            // Tabla con encabezados
            PdfPTable table = new PdfPTable(4);
            table.setWidthPercentage(100);
            table.setWidths(new float[]{3, 2, 2, 2}); // Proporción de columnas

            PdfPCell c1 = new PdfPCell(new Phrase("Producto"));
            PdfPCell c2 = new PdfPCell(new Phrase("Precio"));
            PdfPCell c3 = new PdfPCell(new Phrase("Cantidad"));
            PdfPCell c4 = new PdfPCell(new Phrase("Total"));

            // Color de fondo para encabezados
            c1.setBackgroundColor(BaseColor.LIGHT_GRAY);
            c2.setBackgroundColor(BaseColor.LIGHT_GRAY);
            c3.setBackgroundColor(BaseColor.LIGHT_GRAY);
            c4.setBackgroundColor(BaseColor.LIGHT_GRAY);

            table.addCell(c1);
            table.addCell(c2);
            table.addCell(c3);
            table.addCell(c4);

            // Agrega cada producto del carrito a la tabla
            for (ItemCarro item : carro) {
                table.addCell(item.getProducto().getNombre());
                table.addCell(String.format("$%.2f", item.getProducto().getPrecio()));
                table.addCell(String.valueOf(item.getCantidad()));

                double totalItem = item.getProducto().getPrecio() * item.getCantidad();
                table.addCell(String.format("$%.2f", totalItem));
            }

            document.add(table);

            // Total final de la compra
            Paragraph total = new Paragraph(
                    String.format("\nTotal a pagar: $%.2f", detalleCarro.getTotal()),
                    new Font(Font.FontFamily.HELVETICA, 14, Font.BOLD)
            );
            total.setAlignment(Element.ALIGN_RIGHT);
            document.add(total);

            document.close();

        } catch (DocumentException e) {
            throw new IOException(e);
        }
    }
}