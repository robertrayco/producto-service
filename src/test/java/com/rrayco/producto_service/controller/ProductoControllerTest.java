package com.rrayco.producto_service.controller;

import com.rrayco.producto_service.model.Producto;
import com.rrayco.producto_service.model.TipoProducto;
import com.rrayco.producto_service.service.ProductoService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.boot.test.autoconfigure.web.reactive.WebFluxTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.reactive.server.WebTestClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@WebFluxTest(controllers = ProductoController.class)
public class ProductoControllerTest {

    @MockBean
    private ProductoService productoService;

    private final WebTestClient webTestClient;

    ProductoControllerTest(WebTestClient webTestClient) {
        this.webTestClient = webTestClient;
    }

    @Test
    void crearProductoDebeRetornar200() {
        Producto producto = new Producto(null,"Seguro Vida","Cobertura básica",
                TipoProducto.SEGURO_VIDA,100.0,50000.0,12);
        Producto guardado = new Producto(1L,"Seguro Vida","Cobertura básica",
                TipoProducto.SEGURO_VIDA,100.0,50000.0,12);

        Mockito.when(productoService.crearProducto(producto)).thenReturn(Mono.just(guardado));

        webTestClient.post()
                .uri("/productos")
                .bodyValue(producto)
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.id").isEqualTo(1)
                .jsonPath("$.nombre").isEqualTo("Seguro Vida");
    }

    @Test
    void listarProductosDebeRetornar200() {
        Producto p1 = new Producto(1L,"Seguro Vida","Cobertura básica",
                TipoProducto.SEGURO_VIDA,100.0,50000.0,12);
        Producto p2 = new Producto(2L,"Seguro Salud","Cobertura premium",
                TipoProducto.SEGURO_SALUD,150.0,75000.0,12);

        Mockito.when(productoService.listarProductos()).thenReturn(Flux.just(p1,p2));

        webTestClient.get()
                .uri("/productos")
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$[0].nombre").isEqualTo("Seguro Vida")
                .jsonPath("$[1].nombre").isEqualTo("Seguro Salud");
    }

    @Test
    void obtenerProductoDebeRetornar404SiNoExiste() {
        Mockito.when(productoService.obtenerProducto(99L)).thenReturn(Mono.error(new RuntimeException("Producto no encontrado")));

        webTestClient.get()
                .uri("/productos/99")
                .exchange()
                .expectStatus().isNotFound();
    }
}
