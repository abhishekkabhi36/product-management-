package com.abhishek.productmanagement.service;

public class ProductNotFoundException extends RuntimeException {
    public ProductNotFoundException(Integer id) {
        super("Product not found with ID: " + id);
    }
}
