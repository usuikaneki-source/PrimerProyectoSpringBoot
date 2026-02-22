package com.ferreteria.service;

import com.ferreteria.dto.ProductoDTO;
import com.ferreteria.entity.Producto;
import com.ferreteria.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;

    // Inyección de dependencias (Spring lo hace automático)
    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    // =========================
    // CRUD BÁSICO
    // =========================

    // Crear producto
    public ProductoDTO crearProducto(ProductoDTO dto) {

    Producto producto = new Producto();
    producto.setNombre(dto.getNombre());
    producto.setPrecio(dto.getPrecio());
    producto.setStock(dto.getStock());

    Producto guardado = productoRepository.save(producto);

    return toDTO(guardado);
}



    private ProductoDTO toDTO(Producto producto) {
    ProductoDTO dto = new ProductoDTO();
    dto.setId(producto.getId());
    dto.setNombre(producto.getNombre());
    dto.setPrecio(producto.getPrecio());
    dto.setStock(producto.getStock());
    return dto;
}


    // Listar productos
    public List<ProductoDTO> listarProductos() {
    return productoRepository.findAll()
            .stream()
            .map(this::toDTO)
            .toList();
}


    // Buscar por ID
    public ProductoDTO obtenerPorId(Long id) {
    Producto producto = productoRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

    return toDTO(producto);
}

public ProductoDTO actualizarProducto(Long id, ProductoDTO dto) {

    Producto producto = productoRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

    producto.setNombre(dto.getNombre());
    producto.setPrecio(dto.getPrecio());
    producto.setStock(dto.getStock());

    Producto actualizado = productoRepository.save(producto);

    return toDTO(actualizado);
}



    public void eliminarProducto(Long id) {
    if (!productoRepository.existsById(id)) {
        throw new RuntimeException("Producto no encontrado");
    }
    productoRepository.deleteById(id);
}


    // =========================
    // LÓGICA DE NEGOCIO
    // =========================

    // Validar stock disponible
    public boolean hayStock(Long productoId, int cantidad) {
        Optional<Producto> p = productoRepository.findById(productoId);

        if (p.isEmpty()) return false;

        return p.get().getStock() >= cantidad;
    }

    // Descontar stock
    public void descontarStock(Long productoId, int cantidad) {
        Producto p = productoRepository.findById(productoId)
                .orElseThrow(() -> new RuntimeException("Producto no existe"));

        if (p.getStock() < cantidad) {
            throw new RuntimeException("Stock insuficiente");
        }

        p.setStock(p.getStock() - cantidad);
        productoRepository.save(p);
    }

    // Aumentar stock
    public void aumentarStock(Long productoId, int cantidad) {
        Producto p = productoRepository.findById(productoId)
                .orElseThrow(() -> new RuntimeException("Producto no existe"));

        p.setStock(p.getStock() + cantidad);
        productoRepository.save(p);
    }
}
