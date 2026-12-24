package com.stschool.architecture.repository;

import com.stschool.architecture.model.Product;

import java.util.ArrayList;
import java.util.List;

public class ProductRepository {
    private final List<Product> productList;
/*
    int index = 0;

    Product[] products = new Product[3];
    public Product save(Product product){
        products[index] = product;
        index ++;
        return product;
   }*/

    public ProductRepository() {
        this.productList = new ArrayList<Product>();
    }

    //CRUD Operations
    // Create
    // Read
    // Update
    // Delete
    public Product save(Product product) {
        productList.add(product);
        return product;
    }

    public Product findByName(String name) {
        Product productName = null;
        for (Product product : productList) {
            if (product.getName().equals(name)) {
                productName = product;
            }
        }
        return productName;
    }

    public Product findByCategory(String category) {
        Product productCategory = null;
        for (Product product : productList) {
            if (product.getCategory().equals(category)) {
                productCategory = product;
            }
        }
        return productCategory;
    }

    public Product findByBoth(String category, String name) {
        Product productBoth = null;
        for (Product product : productList) {
            if (product.getCategory().equals(category) && product.getName().equals(name)) {
                productBoth = product;
            }
        }
        return productBoth;
    }

    public List<Product> findAll() {
        return productList;
    }

    public Product update(Product product) {
        for (Product p : productList) {
            int index = 0;
            if (p.getName().equals(product.getName())) {
                productList.set(index, product);
                return product;
            }
            index++;
        }
        return null;
    }

    public Product delete(String name) {
                return productList.remove(findByName(name).getQuantity());
            }
        }


