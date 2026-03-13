package org.example.market.controller;

import jakarta.validation.Valid;
import org.example.market.payload.ProductCreateDTO;
import org.example.market.payload.ProductResponseDTO;
import org.example.market.service.ProductService;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/product")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // Eski getProduct metodini o'rniga yoki yoniga yangi filtr metodini qo'shamiz
    @GetMapping("/filter")
    public ResponseEntity<Page<ProductResponseDTO>> getFiltered(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String search,
            @RequestParam(required = false) BigDecimal minPrice,
            @RequestParam(required = false) BigDecimal maxPrice,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "8") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "desc") String sortDir) {

        return ResponseEntity.ok(productService.getFilteredProducts(search, category, minPrice, maxPrice, page, size, sortBy, sortDir));
    }


    @GetMapping("/{id}")
    public ResponseEntity<ProductResponseDTO> getProductById(@PathVariable Long id) {
        ProductResponseDTO product = productService.getProductById(id);
        return ResponseEntity.ok(product);
    }


    @PostMapping
    public ResponseEntity<?> addProduct(@Valid @RequestBody ProductCreateDTO productDto) {
        try {
            ProductResponseDTO savedProduct = productService.createProduct(productDto);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedProduct);
        } catch (Exception e) {
            e.printStackTrace(); // <--- BU JUDA MUHIM! Konsoldagi qizil yozuvlarni o'qing.
            return ResponseEntity.status(500).body("Xatolik: " + e.getMessage());
        }
    }

    // QAYTARISH: List<ProductResponseDTO> (Entity emas!)
    @GetMapping
    public ResponseEntity<List<ProductResponseDTO>> getProduct() {
        List<ProductResponseDTO> products = productService.getAllProduct();
        return ResponseEntity.ok(products);
    }


    @PutMapping("/{id}")
    public ResponseEntity<ProductResponseDTO> updateProduct(@PathVariable Long id, @Valid @RequestBody ProductCreateDTO productDto) {
        ProductResponseDTO updatedProduct = productService.updateProduct(id, productDto);
        return ResponseEntity.ok(updatedProduct);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable Long id) {
        productService.deleteProductId(id);
        return ResponseEntity.ok("Mahsulot o'chirildi");
    }
}