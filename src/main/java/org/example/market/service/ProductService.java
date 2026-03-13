package org.example.market.service;

import jakarta.validation.Valid;
import org.example.market.payload.ProductCreateDTO;
import org.example.market.payload.ProductResponseDTO;
import org.springframework.data.domain.Page;

import java.math.BigDecimal;
import java.util.List;


public interface ProductService {


    ProductResponseDTO createProduct(@Valid ProductCreateDTO productDto);

    List<ProductResponseDTO> getAllProduct();

    ProductResponseDTO updateProduct(Long id, @Valid ProductCreateDTO productDto);

    void deleteProductId(Long id);

    Page<ProductResponseDTO> getFilteredProducts(String search,String category, BigDecimal minPrice, BigDecimal maxPrice, int page, int size, String sortBy, String sortDir);

    ProductResponseDTO getProductById(Long id);
}
