package com.stschool.architecture.service;

import com.stschool.architecture.exception.ProductExistException;
import com.stschool.architecture.model.Product;
import com.stschool.architecture.repository.ProductRepository;
import com.stschool.architecture.ui.ProductUI;
import com.stschool.architecture.util.ScannerUtil;

import java.util.Scanner;

public class ProductService {
    private final ProductRepository productRepository;

    public ProductService() {
        this.productRepository = new ProductRepository();
    }

    public Product createProduct(Product product) {
        System.out.println("Product Method called");
        // Checks whether the Product is exited
        Product productByName = productRepository.findByName(product.getName());
        if (productByName != null) {
            throw  new ProductExistException("Customer Already Exists");
        }
        product.setManufactureDate("22/09/30");
        return productRepository.save(product);
    }
}
