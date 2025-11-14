package models;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class DetalleCarro {
    private List<ItemCarro> items;

    public DetalleCarro() {
        this.items = new ArrayList<>();
    }

    public void addItemCarro(ItemCarro itemCarro) {
        // Comprueba si el producto ya existe en el carro
        if (items.contains(itemCarro)) {
            // Si existe, incrementa la cantidad
            Optional<ItemCarro> optionalItemCarro = items.stream()
                    .filter(item -> item.equals(itemCarro))
                    .findAny();
            if (optionalItemCarro.isPresent()) {
                ItemCarro i = optionalItemCarro.get();
                i.setCantidad(i.getCantidad() + itemCarro.getCantidad());
            }
        } else {
            // Si no existe, lo añade a la lista
            this.items.add(itemCarro);
        }
    }

    public List<ItemCarro> getItems() {
        return items;
    }

    public double getTotal() {
        // Suma los subtotales de todos los ítems
        Double total = 0.0;
        for (ItemCarro i : items) {
            total += i.getProducto().getPrecio() * i.getCantidad(); // corregido: getCantidad().getPrecio() → getProducto().getPrecio()
        }
        total += total * 0.15; // corregido: se aplica el 15% una sola vez
        return total;
    }

    // Metodo para calcular el subtotal del ítem
    public double getSubtotal() {
        Double subtotal = 0.0;
        for (ItemCarro i : items) {
            subtotal += i.getProducto().getPrecio() * i.getCantidad();
        }
        return subtotal;
    }

    }
