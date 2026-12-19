package com.stschool.architecture.repository;

import com.stschool.architecture.model.Product;

public class ProductRepository {
int index  = 0;
    Product[] products = new Product[3];
    public Product save(Product product){
        products[index] = product;
        index ++;
        return product;
    }
}
