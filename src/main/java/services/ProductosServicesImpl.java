package services;

import models.Producto;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class ProductosServicesImpl implements ProductoService {
    @Override
    public List<Producto> listar() {
        return Arrays.asList(
                new Producto(1L, "Laptop", "Tecnología", 1200.00),
                new Producto(2L, "Mouse", "Tecnología", 25.50),
                new Producto(3L, "Teclado", "Tecnología", 45.00),
                new Producto(4L, "Monitor", "Tecnología", 300.00),
                new Producto(5L, "Silla", "Oficina", 150.00)
        );
    }

    @Override
    public Optional<Producto> porId(Long id) {  // Cambié el nombre aquí a "porId"
        return listar().stream().filter(p -> p.getId().equals(id)).findFirst();
    }
}
