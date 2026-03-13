//package org.example.market;
//
//import com.fasterxml.jackson.databind.ObjectMapper;
//import org.example.market.controller.ProductController;
//import org.example.market.entity.Product;
//import org.example.market.service.ProductService;
//import org.junit.jupiter.api.Test;
//import org.mockito.Mockito;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
//import org.springframework.http.MediaType;
//import org.springframework.test.context.bean.override.mockito.MockitoBean;
//import org.springframework.test.web.servlet.MockMvc;
//
//import java.math.BigDecimal;
//import java.util.List;
//
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
//
//@WebMvcTest(ProductController.class)
//class ProductControllerTest {
//
//    @Autowired
//    private MockMvc mockMvc;
//
//    @MockitoBean
//    private ProductService productService;
//
//    @Autowired
//    private ObjectMapper objectMapper;
//
//    // -------------------- POST --------------------
//    @Test
//    void addProduct() throws Exception {
//
//        Product product = new Product(1L, "Phone", BigDecimal.valueOf(1000),1);
//
//        Mockito.when(productService.createProduct(Mockito.any(Product.class)))
//                .thenReturn(product);
//
//        mockMvc.perform(post("/product")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content(objectMapper.writeValueAsString(product)))
//                .andExpect(status().isCreated())
//                .andExpect(jsonPath("$.productName").value("Phone"))
//                .andExpect(jsonPath("$.price").value(1000));
//    }
//
//    // -------------------- GET --------------------
//    @Test
//    void getAllProducts() throws Exception {
//        List<Product> products = List.of(
//                new Product(1L, "Phone", BigDecimal.valueOf(1000),1),
//                new Product(2L, "Laptop", BigDecimal.valueOf(1200),2)
//        );
//
//        Mockito.when(productService.getAllProduct())
//                .thenReturn(products);
//
//        mockMvc.perform(get("/product"))
//                .andExpect(status().isOk())
//                .andExpect(jsonPath("$").isArray())
//                .andExpect(jsonPath("$.length()").value(2))
//                .andExpect(jsonPath("$[0].productName").value("Phone"));
//    }
//
//    // -------------------- PUT --------------------
//    @Test
//    void updateProduct() throws Exception {
//
//        Product updated = new Product(1L, "Updated Phone", BigDecimal.valueOf(1500),3);
//
//        Mockito.when(productService.updateProduct(Mockito.eq(1L), Mockito.any(Product.class)))
//                .thenReturn(updated);
//
//        mockMvc.perform(put("/product/1")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content(objectMapper.writeValueAsString(updated)))
//                .andExpect(status().isOk())
//                .andExpect(jsonPath("$.productName").value("Updated Phone"))
//                .andExpect(jsonPath("$.price").value(1500));
//    }
//
//    // -------------------- DELETE --------------------
//    @Test
//    void deleteProduct() throws Exception {
//
//        mockMvc.perform(delete("/product/1"))
//                .andExpect(status().isOk())
//                .andExpect(content().string("Mahsulot o'chirildi"));
//    }
//}
