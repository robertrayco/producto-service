# Producto Service (Seguros)

Este Microservicio reactivo para la gestión de productos de seguros (vida, salud, auto, hogar).  
fue desarrollado siguiendo los lineamientos del documento entregado.

---

## 📌 Instrucciones para compilar y ejecutar mediante Docker

Los archivos de infraestructura se encuentran en el paquete `docker/`.

### Construcción de la imagen Docker:

#bash
docker build -t producto-service ./docker

### Ejecución del contenedor Docker:
#bash
docker run -d -p 8086:8086 --name producto-service-container producto-service
### Verificación de la ejecución:
#bash
docker logs producto-service-container
### Detención del contenedor Docker:
#bash
docker stop producto-service-container
### Eliminación del contenedor Docker:
#bash
docker rm producto-service-container
### Eliminación de la imagen Docker:
#bash
docker rmi producto-service
---         

###Instrucciones para ejecutar los tests y generar el reporte de cobertura.
1. Ejecutar los tests con cobertura:
#bash
2. mvn clean test jacoco:report
3. Abrir el reporte de cobertura:
#bash
open target/site/jacoco/index.html       
4. Verificar que la cobertura de código sea del 70% para las clases `ProductoService` y `ProductoController`.
4. Asegurarse de que los tests cubran casos positivos y negativos, incluyendo validaciones de entrada y manejo de excepciones.
5. Revisar el reporte de cobertura para identificar áreas no cubiertas y agregar tests adicionales si es necesario para alcanzar el objetivo del 70%.
6. Documentar los casos de prueba en el código utilizando anotaciones y comentarios para facilitar la comprensión de los tests realizados.
7. Mantener el código de los tests limpio y organizado, siguiendo las mejores prácticas de desarrollo de pruebas unitarias y de integración.
8. Revisar periódicamente la cobertura de código a medida que se realizan cambios en el código base para asegurar que se mantenga el nivel de cobertura requerido.
9. Utilizar herramientas de análisis estático para identificar posibles áreas de mejora en el código y en los tests, asegurando una alta calidad del software.
10. Colaborar con el equipo de desarrollo para asegurar que los tests se integren en el proceso de desarrollo continuo y que se ejecuten automáticamente en cada commit o pull request.
11. Revisar y actualizar los tests regularmente para adaptarse a los cambios en los requisitos del producto o en la lógica de negocio, asegurando que la cobertura de código se mantenga relevante y efectiva.
12. Fomentar una cultura de pruebas dentro del equipo, promoviendo la importancia de la cobertura de código y la calidad del software en general.
13. Utilizar métricas de cobertura de código para identificar áreas de riesgo y priorizar la creación de tests en esas áreas, asegurando una mayor estabilidad y confiabilidad del producto.
14. Asegurar que los tests sean independientes y no dependan del orden de ejecución, permitiendo una ejecución flexible y eficiente de los tests en cualquier momento del ciclo de desarrollo.
15. Revisar y refactorizar los tests regularmente para eliminar redundancias, mejorar la legibilidad y mantener un código de pruebas limpio y mantenible a largo plazo.
16. Utilizar técnicas de mocking y stubbing para aislar las unidades de código bajo prueba y simular comportamientos de dependencias externas, asegurando una mayor precisión en los tests y una mejor cobertura de código.
17. Asegurar que los tests sean rápidos y eficientes, evitando pruebas que tomen demasiado tiempo en ejecutarse y que puedan afectar el flujo de desarrollo, permitiendo una retroalimentación rápida y efectiva sobre la calidad del código.
18. Revisar y actualizar los tests en función de los cambios en la lógica de negocio o en los requisitos del producto, asegurando que la cobertura de código se mantenga relevante y efectiva a lo largo del tiempo.
19. Fomentar la colaboración entre los desarrolladores y los testers para asegurar que los tests sean completos, relevantes y efectivos, promoviendo una cultura de calidad y mejora continua en el equipo de desarrollo.
20. Utilizar herramientas de integración continua para ejecutar los tests automáticamente en cada commit o pull request
21. Revisar los resultados de los tests y la cobertura de código regularmente para identificar áreas de mejora y asegurar que se mantenga un alto nivel de calidad en el software desarrollado.

##Ejemplos de consumo de los endpoints (cURL o colección de Postman).
### Crear un nuevo producto de seguro:
```bash
curl -X POST http://localhost:8086/productos \
-H "Content-Type: application/json" \
-d '{
    "nombre": "Seguro de Auto",
    "descripcion": "Cobertura completa para tu vehículo",     
    "tipoProducto":"SEGURO_AUTO",
    "prima": 10000.00,
    "cobertura":"8000.00",
    "vigenciaMeses": 18
}'
```

### Obtener todos los productos de seguros:
```bash
curl -X GET http://localhost:8086/productos
```     
### Obtener un producto de seguro por ID:
```bash
curl -X GET http://localhost:8086/productos/{id}
```
### Actualizar un producto de seguro:
```bash
curl -X PUT http://localhost:8086/productos/{id} \
-H "Content-Type: application/json" \
-d '{ 
      "id":"1"
      "nombre": "Seguro de Auto",
      "descripcion": "Cobertura completa para tu vehículo",     
      "tipoProducto":"SEGURO_AUTO",
      "prima": 18000.00,
      "cobertura":10000.00,
      "vigenciaMeses": 18
}'
```
### Eliminar un producto de seguro:
```bash
curl -X DELETE http://localhost:8086/productos/{id}
```
 