package com.stschool.architecture.controller;

import com.stschool.architecture.model.Product;
import com.stschool.architecture.service.ProductService;

public class ProductController {

    private final ProductService productService = new ProductService();

    public  Product  createProduct(Product product){
      /*  System.out.println("Creating product...");
        System.out.println("Product Name : " + product.getName());
        System.out.println("Product Description : " + product.getDescription());
        System.out.println("Product Price : " + product.getPrice());
        System.out.println("Product Quantity : " + product.getQuantity());
        System.out.println("Product Category : " + product.getCategory());
        System.out.println("Product Manufacture Date : " + product.getManufactureDate());

       */
        Product createdProduct = productService.createProduct(product);
        return createdProduct;
    }
}

