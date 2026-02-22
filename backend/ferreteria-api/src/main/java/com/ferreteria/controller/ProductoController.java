package com.ferreteria.controller;

import com.ferreteria.dto.ProductoDTO;
import com.ferreteria.service.ProductoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    private final ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    // =========================
    // CRUD
    // =========================

    // Crear producto
    @PostMapping
     public ProductoDTO crear(@RequestBody ProductoDTO productoDTO) {
        return productoService.crearProducto(productoDTO);
    }

    // Listar productos
    @GetMapping
    public List<ProductoDTO> listar()
    {
        return productoService.listarProductos();
    }

    // Buscar por ID
    @GetMapping("/{id}")
    public ProductoDTO obtenerPorId(@PathVariable Long id) {
    return productoService.obtenerPorId(id);
    }


    @PutMapping("/{id}")
    public ProductoDTO actualizar(@PathVariable Long id,
                               @RequestBody ProductoDTO productoDTO) {
    return productoService.actualizarProducto(id, productoDTO);
    }

    // Eliminar producto
    @DeleteMapping("/{id}")
    public String eliminar(@PathVariable Long id) {
    productoService.eliminarProducto(id);
    return "Producto eliminado correctamente";
    }


    // =========================
    // LÓGICA DE NEGOCIO
    // =========================

    // Descontar stock
    @PutMapping("/{id}/descontar/{cantidad}")
    public String descontarStock(@PathVariable Long id, @PathVariable int cantidad) {
        productoService.descontarStock(id, cantidad);
        return "Stock descontado correctamente";
    }

    // Aumentar stock
    @PutMapping("/{id}/aumentar/{cantidad}")
    public String aumentarStock(@PathVariable Long id, @PathVariable int cantidad) {
        productoService.aumentarStock(id, cantidad);
        return "Stock aumentado correctamente";
    }

    // Validar stock
    @GetMapping("/{id}/stock/{cantidad}")
    public boolean validarStock(@PathVariable Long id, @PathVariable int cantidad) {
        return productoService.hayStock(id, cantidad);
    }
}
