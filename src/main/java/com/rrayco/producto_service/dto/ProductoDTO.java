package com.rrayco.producto_service.dto;

import com.rrayco.producto_service.model.TipoProducto;

public record ProductoDTO(
        String nombre,
        String descripcion,
        TipoProducto tipoProducto,
        Double prima,
        Double cobertura,
        Integer vigenciaMeses
)
{}
