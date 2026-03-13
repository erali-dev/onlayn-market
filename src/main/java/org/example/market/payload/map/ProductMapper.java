package org.example.market.payload.map;

import org.example.market.entity.Product;
import org.example.market.payload.ProductResponseDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    ProductResponseDTO toDto(Product product);
}
