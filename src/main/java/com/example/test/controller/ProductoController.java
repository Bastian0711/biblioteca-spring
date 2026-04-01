package com.example.test.controller;

import com.example.test.model.Producto;
import com.example.test.service.ProductoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/productos")
public class ProductoController {

    private final ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    @GetMapping
    public ResponseEntity<List<Producto>> listarProductos() {
        return new ResponseEntity<>(productoService.obtenerTodos(), HttpStatus.OK);
    }

    // Endpoint usando la validación manual del servicio
    @PostMapping("/manual")
    public ResponseEntity<?> crearConValidacionManual(@RequestBody Producto producto) {

        List<String> errores = productoService.validarProductoManual(producto);

        if (!errores.isEmpty()) {
            // Si hay errores, se detiene el proceso y se retorna la lista completa al
            // cliente
            return new ResponseEntity<>(errores, HttpStatus.BAD_REQUEST);
        }

        // Si la lista está vacía, se guarda exitosamente
        Producto nuevoProducto = productoService.guardarProducto(producto);
        return new ResponseEntity<>(nuevoProducto, HttpStatus.CREATED);
    }

    @DeleteMapping("/{nombre}")
    public ResponseEntity<String> eliminarProducto(@PathVariable String nombre) {
        boolean eliminado = productoService.eliminarPorNombre(nombre);
        if (eliminado) {
            return new ResponseEntity<>("Producto eliminado", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Producto no encontrado", HttpStatus.NOT_FOUND);
        }
    }
}
