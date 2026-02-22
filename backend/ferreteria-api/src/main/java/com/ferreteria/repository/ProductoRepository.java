package com.ferreteria.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ferreteria.entity.Producto;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {

    // Aquí después podemos agregar consultas personalizadas
    // Ejemplo:
    // List<Producto> findByCategoria(String categoria);
}
