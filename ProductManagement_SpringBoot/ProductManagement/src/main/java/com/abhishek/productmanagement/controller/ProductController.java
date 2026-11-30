package com.abhishek.productmanagement.controller;

import com.abhishek.productmanagement.dto.ProductDTO;
import com.abhishek.productmanagement.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {
    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProductDTO addProduct(@Valid @RequestBody ProductDTO dto) {
        return service.addProduct(dto);
    }

    @GetMapping
    public List<ProductDTO> getAllProducts() {
        return service.getAllProducts();
    }

    @GetMapping("/{productId}")
    public ProductDTO getProductById(@PathVariable Integer productId) {
        return service.getProductById(productId);
    }

    @PutMapping("/{productId}")
    public ProductDTO updateProduct(@PathVariable Integer productId,
                                    @Valid @RequestBody ProductDTO dto) {
        return service.updateProduct(productId, dto);
    }

    @DeleteMapping("/{productId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteProduct(@PathVariable Integer productId) {
        service.deleteProduct(productId);
    }

    @GetMapping("/reports/price")
    public List<ProductDTO> getByMinimumPrice(@RequestParam BigDecimal minPrice) {
        return service.getProductsByMinimumPrice(minPrice);
    }

    @GetMapping("/reports/category")
    public List<ProductDTO> getByCategory(@RequestParam String category) {
        return service.getProductsByCategory(category);
    }

    @GetMapping("/reports/top-stock")
    public List<ProductDTO> getTopStock(@RequestParam int limit) {
        return service.getTopStockProducts(limit);
    }
}
