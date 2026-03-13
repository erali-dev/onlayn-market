package org.example.market.service.impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.example.market.category.ProductSpecifications;
import org.example.market.entity.Product;
import org.example.market.exception.ResourceNotFoundException;
import org.example.market.payload.ProductCreateDTO;
import org.example.market.payload.ProductResponseDTO;
import org.example.market.repository.ProductRepository;
import org.example.market.service.ProductService;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;

    @Override
    @Transactional
    public ProductResponseDTO createProduct(ProductCreateDTO productDto) {
        Product product = new Product();
        product.setName(productDto.getName());
        product.setPrice(productDto.getPrice());
        product.setStockQuantity(productDto.getStockQuantity());
        product.setDescription(productDto.getDescription());
        product.setCategory(productDto.getCategory());
        product.setImage(productDto.getImage());

        Product savedProduct = productRepository.save(product);

        return toResponseDTO(savedProduct);
    }

    @Override
    public List<ProductResponseDTO> getAllProduct() {
        return productRepository.findAll().stream()
                .map(this::toResponseDTO)
                .toList();
    }

    @Override
    @Transactional
    public ProductResponseDTO updateProduct(Long id, ProductCreateDTO productDto) {

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException( "Mahsulot topilmadi","tugagan",id));

        product.setName(productDto.getName());
        product.setPrice(productDto.getPrice());
        product.setStockQuantity(productDto.getStockQuantity());
        product.setDescription(productDto.getDescription());
        product.setCategory(productDto.getCategory());
        product.setImage(productDto.getImage());

        Product updatedProduct = productRepository.save(product);

        return toResponseDTO(updatedProduct);
    }

    @Override
    @Transactional
    public void deleteProductId(Long id) {
        // 1. Mahsulotni bazadan qidiramiz
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Mahsulot topilmadi", "id", id));
        // 2. Soft Delete: shunchaki flagni o'zgartiramiz
        product.setDeleted(true);
        // 3. Saqlaymiz (Hibernate avtomatik UPDATE yuboradi)
        productRepository.save(product);
    }

    @Override
    public Page<ProductResponseDTO> getFilteredProducts(String search,String category, BigDecimal minPrice, BigDecimal maxPrice, int page, int size, String sortBy, String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, Math.min(size, 100), sort);

        // Specification ga search parametrini ham beramiz
        Specification<Product> spec = ProductSpecifications.filterProducts(search, category, minPrice, maxPrice);

        return productRepository.findAll(spec, pageable).map(this::toResponseDTO);
    }



    @Override
    public ProductResponseDTO getProductById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Mahsulot topilmadi! ID: " + id));

        return toResponseDTO(product);
    }

    private ProductResponseDTO toResponseDTO(Product product) {
        ProductResponseDTO dto = new ProductResponseDTO();
        dto.setId(product.getId());
        dto.setName(product.getName());
        dto.setPrice(product.getPrice());
        dto.setStockQuantity(product.getStockQuantity());
        dto.setDescription(product.getDescription());
        dto.setCategory(product.getCategory());
        dto.setImage(product.getImage());
        dto.setCreatedAt(product.getCreatedAt());
        return dto;
    }
}



