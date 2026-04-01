package com.example.test.service;

import com.example.test.model.Producto;
import com.example.test.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;

    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    // Listar todos los productos
    public List<Producto> obtenerTodos() {
        return productoRepository.findAll();
    }

    // MÉTODO DE VALIDACIÓN MANUAL
    public List<String> validarProductoManual(Producto producto) {
        List<String> errores = new ArrayList<>();

        if (producto.getNombre() == null || producto.getNombre().trim().isEmpty()) {
            errores.add("Error: El nombre del producto es obligatorio.");
        }
        if (producto.getPrecio() == null || producto.getPrecio() <= 0) {
            errores.add("Error: El precio es obligatorio y debe ser mayor a cero.");
        }
        if (producto.getCategoria() == null || producto.getCategoria().trim().isEmpty()) {
            errores.add("Error: La categoría del producto es obligatoria.");
        }

        return errores; 
    }

    // Guardado en base de datos
    public Producto guardarProducto(Producto producto) {
        return productoRepository.save(producto);
    }

    // Eliminación por nombre
    public boolean eliminarPorNombre(String nombre) {
        if (productoRepository.existsByNombreIgnoreCase(nombre)) {
            productoRepository.deleteByNombreIgnoreCase(nombre);
            return true; 
        }
        return false; 
    }
}
