package com.stschool.architecture.ui;

import com.stschool.architecture.controller.ProductController;
import com.stschool.architecture.model.Product;

import java.util.Scanner;

public class ProductUI {

    public  void addProduct(){
        System.out.println("Add a product");
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter the product name:");
        String name = sc.nextLine();
        System.out.println("Please enter the product price:");
        double price = sc.nextDouble();
        System.out.println("Please enter the product quantity:");
        int quantity = sc.nextInt();
        System.out.println("Please enter the product category:");
        String category = sc.next();
        System.out.println("Please enter the product description:");
        String description = sc.next();
        Product product = new Product();
        product.setName(name);
        product.setPrice(price);
        product.setQuantity(quantity);
        product.setCategory(category);
        product.setDescription(description);
        ProductController productController = new ProductController();
        System.out.println(product);
        Product creted =  productController.createProduct(product);
        System.out.println( "Product Details " + creted);
    }
}
