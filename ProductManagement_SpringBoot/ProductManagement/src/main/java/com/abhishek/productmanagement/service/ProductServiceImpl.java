package com.abhishek.productmanagement.service;

import com.abhishek.productmanagement.dto.ProductDTO;
import com.abhishek.productmanagement.entity.Product;
import com.abhishek.productmanagement.repository.ProductRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {
    private static final int LOW_STOCK_THRESHOLD = 5;
    private final ProductRepository repository;

    public ProductServiceImpl(ProductRepository repository) {
        this.repository = repository;
    }

    @Override
    public ProductDTO addProduct(ProductDTO dto) {
        Product product = new Product();
        copyToEntity(dto, product);
        return toDto(repository.save(product));
    }

    @Override
    public List<ProductDTO> getAllProducts() {
        return repository.findAll().stream().map(this::toDto).toList();
    }

    @Override
    public ProductDTO getProductById(Integer productId) {
        return toDto(findProduct(productId));
    }

    @Override
    public ProductDTO updateProduct(Integer productId, ProductDTO dto) {
        Product product = findProduct(productId);
        copyToEntity(dto, product);
        return toDto(repository.save(product));
    }

    @Override
    public void deleteProduct(Integer productId) {
        repository.delete(findProduct(productId));
    }

    @Override
    public List<ProductDTO> getProductsByMinimumPrice(BigDecimal minPrice) {
        return repository.findByPriceGreaterThanEqual(minPrice).stream().map(this::toDto).toList();
    }

    @Override
    public List<ProductDTO> getProductsByCategory(String category) {
        return repository.findByCategoryIgnoreCase(category).stream().map(this::toDto).toList();
    }

    @Override
    public List<ProductDTO> getTopStockProducts(int limit) {
        if (limit < 1 || limit > 100) {
            throw new IllegalArgumentException("limit must be between 1 and 100");
        }
        return repository.findByOrderByQuantityDesc(PageRequest.of(0, limit))
                .stream().map(this::toDto).toList();
    }

    private Product findProduct(Integer productId) {
        return repository.findById(productId)
                .orElseThrow(() -> new ProductNotFoundException(productId));
    }

    private void copyToEntity(ProductDTO dto, Product product) {
        product.setProductName(dto.getProductName());
        product.setCategory(dto.getCategory());
        product.setPrice(dto.getPrice());
        product.setQuantity(dto.getQuantity());
    }

    private ProductDTO toDto(Product product) {
        ProductDTO dto = new ProductDTO();
        dto.setProductId(product.getProductId());
        dto.setProductName(product.getProductName());
        dto.setCategory(product.getCategory());
        dto.setPrice(product.getPrice());
        dto.setQuantity(product.getQuantity());
        dto.setLowStock(product.getQuantity() <= LOW_STOCK_THRESHOLD);
        return dto;
    }
}
