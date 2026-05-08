package com.rrayco.producto_service.repository;

import com.rrayco.producto_service.model.Producto;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;

public interface ProductoRepository extends ReactiveCrudRepository<Producto, Long> {
}
