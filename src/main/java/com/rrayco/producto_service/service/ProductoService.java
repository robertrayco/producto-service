package com.rrayco.producto_service.service;

import com.rrayco.producto_service.exception.ProductoNotFoundException;
import com.rrayco.producto_service.model.Producto;
import com.rrayco.producto_service.repository.ProductoRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.Optional;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;

    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    public Mono<Producto> crearProducto(Producto producto) {
        return Optional.ofNullable(producto)
                .map(productoRepository::save)
                .orElse(Mono.error(new IllegalArgumentException("El producto es null, es inválido")))
                .onErrorResume(e -> Mono.error(new RuntimeException("Error al crear el producto", e)));
    }

    public Flux<Producto> listarProductos() {
        return productoRepository.findAll().switchIfEmpty(Flux.empty());
    }

    public Mono<Producto> obtenerProducto(Long id) {
        return Optional.ofNullable(id)
                .map(productoRepository::findById)
                .orElse(Mono.error(new IllegalArgumentException("ID inválido")))
                .switchIfEmpty(Mono.error(new ProductoNotFoundException(id)))
                .onErrorResume(e -> Mono.error(new RuntimeException("Error al obtener producto", e)));
    }

    public Mono<Producto> actualizarProducto(Long id, Producto nuevo) {
        return productoRepository.findById(id)
                .flatMap(existing -> {
                    Producto actualizado = Optional.ofNullable(nuevo)
                            .map(p -> new Producto(
                                    existing.getId(),
                                    Optional.ofNullable(p.getNombre()).orElse(existing.getNombre()),
                                    Optional.ofNullable(p.getDescripcion()).orElse(existing.getDescripcion()),
                                    Optional.ofNullable(p.getTipoProducto()).orElse(existing.getTipoProducto()),
                                    Optional.ofNullable(p.getPrima()).orElse(existing.getPrima()),
                                    Optional.ofNullable(p.getCobertura()).orElse(existing.getCobertura()),
                                    Optional.ofNullable(p.getVigenciaMeses()).orElse(existing.getVigenciaMeses())
                            ))
                            .orElse(existing);
                    return productoRepository.save(actualizado);
                })
                .switchIfEmpty(Mono.error(new ProductoNotFoundException(id)))
                .onErrorResume(e -> Mono.error(new RuntimeException("Error al actualizar los datos del producto", e)));
    }

    public Mono<Void> eliminarProducto(Long id) {
        return Optional.ofNullable(id)
                .map(productoRepository::deleteById)
                .orElse(Mono.error(new IllegalArgumentException("ID inválido")))
                .onErrorResume(e -> Mono.error(new RuntimeException("Error al eliminar el producto con ID: " + id, e)));
    }
}
