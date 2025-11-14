package services;

import models.Producto;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class ProductoServiceImpl implements ProductoService {

    @Override
    public List<Producto> listar() {
        // Devuelve una lista harcoded de productos
        return Arrays.asList(
                new Producto(1L, "notebook", "computacion", 175),
                new Producto(2L, "mesa escritorio", "oficina", 100),
                new Producto(3L, "teclado mecanico", "computacion", 400)
        );
    }

    @Override
    public Optional<Producto> porId(long id) {
        return Optional.empty();
    }

    @Override
    public Optional<Producto> porId(Long id) {
        // Busca el producto por ID usando streams
        return listar().stream()
                .filter(p -> p.getId().equals(id))
                .findAny();
    }
}