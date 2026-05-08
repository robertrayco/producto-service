package com.rrayco.producto_service.service;

import com.rrayco.producto_service.exception.ProductoNotFoundException;
import com.rrayco.producto_service.model.Producto;
import com.rrayco.producto_service.model.TipoProducto;
import com.rrayco.producto_service.repository.ProductoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import static org.mockito.Mockito.when;


public class ProductoServiceTest {
    ProductoRepository productoRepository;
    ProductoService productoService;

    @BeforeEach
    void setup() {
        productoRepository = Mockito.mock(ProductoRepository.class);
        productoService = new ProductoService(productoRepository);
    }

    @Test
    void crearProductoDebeResponderProductoGuardadoConExito() {
        Producto producto = new Producto();
        producto.setId(null);
        producto.setNombre("Seguro Vida");
        producto.setDescripcion("Cobertura básica");
        producto.setTipoProducto(TipoProducto.SEGURO_VIDA);
        producto.setPrima(150.0);
        producto.setCobertura(15000.0);
        producto.setVigenciaMeses(12);

        Producto guardado = new Producto();
        guardado.setId(1L);
        guardado.setNombre("Seguro Vida");
        guardado.setDescripcion("Cobertura básica");
        guardado.setTipoProducto(TipoProducto.SEGURO_VIDA);
        guardado.setPrima(150.0);
        guardado.setCobertura(15000.0);
        guardado.setVigenciaMeses(12);

        when(productoRepository.save(producto)).thenReturn(Mono.just(guardado));

        StepVerifier.create(productoService.crearProducto(producto))
                .expectNextMatches(p -> p.getId() != null && p.getNombre().equals("Seguro Vida"))
                .verifyComplete();
    }

    @Test
    void obtenerProductoDebeRetornarProducto() {
        Producto producto = new Producto();
        producto.setId(1L);
        producto.setNombre("Seguro Auto");
        producto.setDescripcion("Cobertura completa");
        producto.setTipoProducto(TipoProducto.SEGURO_AUTO);
        producto.setPrima(200.0);
        producto.setCobertura(100000.0);
        producto.setVigenciaMeses(24);

        when(productoRepository.findById(1L)).thenReturn(Mono.just(producto));

        StepVerifier.create(productoService.obtenerProducto(1L))
                .expectNextMatches(p -> p.getTipoProducto() == TipoProducto.SEGURO_AUTO)
                .verifyComplete();
    }

    @Test
    void obtenerProductoDebeRetornarErrorSiNoExiste() {
        when(productoRepository.findById(99L)).thenReturn(Mono.empty());

        StepVerifier.create(productoService.obtenerProducto(99L))
                .expectError(ProductoNotFoundException.class)
                .verify();
    }

    @Test
    void listarProductosDebeRetornarFlux() {
        Producto p1 = new Producto();
        p1.setId(1L);
        p1.setNombre("Seguro Vida");
        p1.setDescripcion("Cobertura básica");
        p1.setTipoProducto(TipoProducto.SEGURO_VIDA);
        p1.setPrima(100.0);
        p1.setCobertura(50000.0);
        p1.setVigenciaMeses(12);

        Producto p2 = new Producto();
        p2.setId(2L);
        p2.setNombre("Seguro Salud");
        p2.setDescripcion("Cobertura premium");
        p2.setTipoProducto(TipoProducto.SEGURO_SALUD);
        p2.setPrima(150.0);
        p2.setCobertura(75000.0);
        p2.setVigenciaMeses(12);

        when(productoRepository.findAll()).thenReturn(Flux.just(p1, p2));

        StepVerifier.create(productoService.listarProductos())
                .expectNextCount(2)
                .verifyComplete();
    }

}
