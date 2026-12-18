package com.stschool.architecture.controller;

import com.stschool.architecture.model.Product;

public class ProductController {
    public void createProduct(Product product){
        System.out.println("Creating product...");
        System.out.println("Product Name : " + product.name);
        System.out.println("Product Description : " + product.description);
        System.out.println("Product Price : " + product.price);
        System.out.println("Product Quantity : " + product.quantity);
        System.out.println("Product Category : " + product.category);
    }
}
