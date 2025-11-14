package services;

/*
 * Clase Producto
 * Autores: Erick Sanguña,Ian Morales,Jesus Viera
 *
 * Fecha: 11/11/2025
 */
/*
 * plantilla que va a implemnetar atributos a otras clases en forma de listas
 * que contiene los productos
 * */

import models.Producto;

import java.util.List;
import java.util.Optional;

public interface ProductoService {

    List<Producto> listar();
    Optional<Producto> porId(long id);

    Optional<Producto> porId(Long id);
}
