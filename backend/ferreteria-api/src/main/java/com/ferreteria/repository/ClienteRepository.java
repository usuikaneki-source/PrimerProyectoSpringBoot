package com.ferreteria.repository;

import com.ferreteria.entity.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {

    // búsquedas personalizadas futuras
    Cliente findByDni(String dni);
    Cliente findByRuc(String ruc);
}
