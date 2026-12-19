package com.stschool.architecture.service;

import com.stschool.architecture.model.Product;
import com.stschool.architecture.repository.ProductRepository;

public class ProductService {
    public Product createProduct(Product product) {
        System.out.println("Product Details  : " + product);
        product.setAvailable(true);
        product.setManufactureDate("221030");
        ProductRepository  productRepository = new ProductRepository();
         return productRepository.save(product);
    }
}
