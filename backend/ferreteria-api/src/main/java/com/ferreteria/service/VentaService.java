package com.ferreteria.service;

import com.ferreteria.entity.*;
import com.ferreteria.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
public class VentaService {

    private final VentaRepository ventaRepository;
    private final DetalleVentaRepository detalleVentaRepository;
    private final ProductoRepository productoRepository;

    public VentaService(VentaRepository ventaRepository,
                        DetalleVentaRepository detalleVentaRepository,
                        ProductoRepository productoRepository) {
        this.ventaRepository = ventaRepository;
        this.detalleVentaRepository = detalleVentaRepository;
        this.productoRepository = productoRepository;
    }

    // ===== LÓGICA REAL DE NEGOCIO =====
    @Transactional
    public Venta registrarVenta(Venta venta) {

        double total = 0;

        for (DetalleVenta d : venta.getDetalles()) {

            Producto p = productoRepository.findById(d.getProducto().getId())
                    .orElseThrow(() -> new RuntimeException("Producto no existe"));

            // Validar stock
            if (p.getStock() < d.getCantidad()) {
                throw new RuntimeException("Stock insuficiente para: " + p.getNombre());
            }

            // Calcular precios
            d.setPrecioUnitario(p.getPrecio());
            d.setSubtotal(p.getPrecio() * d.getCantidad());
            d.setVenta(venta);

            // Descontar stock
            p.setStock(p.getStock() - d.getCantidad());
            productoRepository.save(p);

            total += d.getSubtotal();
        }

        venta.setTotal(total);

        // Guardar venta
        Venta ventaGuardada = ventaRepository.save(venta);

        // Guardar detalles
        for (DetalleVenta d : venta.getDetalles()) {
            detalleVentaRepository.save(d);
        }

        return ventaGuardada;
    }
}
