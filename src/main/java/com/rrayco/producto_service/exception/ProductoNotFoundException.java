package com.rrayco.producto_service.exception;

public class ProductoNotFoundException extends RuntimeException {
    public ProductoNotFoundException(Long id) {
        super("El producto con el ID: " + id + " no se encuentra registrado.");
    }
}
