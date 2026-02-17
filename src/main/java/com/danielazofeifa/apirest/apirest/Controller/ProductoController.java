package com.danielazofeifa.apirest.apirest.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.lang.NonNull;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.danielazofeifa.apirest.apirest.Entities.Producto;
import com.danielazofeifa.apirest.apirest.Repositories.ProductoRepository;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/productos")

public class ProductoController {

    @Autowired
    private ProductoRepository productoRepository;

    @GetMapping
    public List<Producto> getAllProductos() {
        return productoRepository.findAll();
    }

    @PostMapping
    @SuppressWarnings("null")
    public Producto crearProducto(@RequestBody @NonNull Producto producto) {
        return productoRepository.save(producto);
    }

    @PutMapping("/{id}") // http put, CRUD: U
    @SuppressWarnings("null")
    public Producto actualizarProducto(@PathVariable @NonNull Long id, @RequestBody @NonNull Producto detallesProducto) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("No se encontro el producto con el Id " + id));

        producto.setNombre(detallesProducto.getNombre());
        producto.setPrecio(detallesProducto.getPrecio());

        return productoRepository.save(producto);
    }

    @DeleteMapping("/{id}") // Metodo http Delete, CRUD: D
    @SuppressWarnings({"null", "unchecked"})
    public String borrarProducto(@PathVariable @NonNull Long id) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("No se encontró el producto con el Id " + id));

        productoRepository.delete(producto);
        return "El producto con el Id " + id + " fue eliminado";
    }

}
