package com.rrayco.producto_service.mapper;

import com.rrayco.producto_service.dto.ProductoDTO;
import com.rrayco.producto_service.model.Producto;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface ProductoMapper {
    ProductoMapper INSTANCE = Mappers.getMapper(ProductoMapper.class);
    Producto toProducto(ProductoDTO productoDTO);
    ProductoDTO toProductoDTO(Producto model);
}
