package com.ferreteria.dto;

import java.util.List;

public class VentaRequestDTO {

    private Long idCliente;
    private String metodoPago;
    private List<DetalleVentaDTO> items;

    public Long getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(Long idCliente) {
        this.idCliente = idCliente;
    }

    public String getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(String metodoPago) {
        this.metodoPago = metodoPago;
    }

    public List<DetalleVentaDTO> getItems() {
        return items;
    }

    public void setItems(List<DetalleVentaDTO> items) {
        this.items = items;
    }
}
