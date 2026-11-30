package com.abhishek.productmanagement.service;

import com.abhishek.productmanagement.dto.ProductDTO;
import java.math.BigDecimal;
import java.util.List;

public interface ProductService {
    ProductDTO addProduct(ProductDTO dto);
    List<ProductDTO> getAllProducts();
    ProductDTO getProductById(Integer productId);
    ProductDTO updateProduct(Integer productId, ProductDTO dto);
    void deleteProduct(Integer productId);
    List<ProductDTO> getProductsByMinimumPrice(BigDecimal minPrice);
    List<ProductDTO> getProductsByCategory(String category);
    List<ProductDTO> getTopStockProducts(int limit);
}
