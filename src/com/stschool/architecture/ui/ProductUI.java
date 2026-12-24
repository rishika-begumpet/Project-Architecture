package com.stschool.architecture.ui;

import com.stschool.architecture.controller.ProductController;
import com.stschool.architecture.model.Product;
import com.stschool.architecture.service.ProductService;
import com.stschool.architecture.util.ScannerUtil;

import java.util.Scanner;

public class ProductUI {
    private final ProductController productController;

    public ProductUI() {
        this.productController  = new ProductController() ;
    }

    public void addProduct() {
        System.out.println("Add a product");
        Scanner scanner = ScannerUtil.getScanner();
        scanner.nextLine();
        System.out.println("Please enter the product name:");
        String name = scanner.nextLine();
        System.out.println("Please enter the product price:");
        double price = scanner.nextDouble();
        System.out.println("Please enter the product quantity:");
        int quantity = scanner.nextInt();
        System.out.println("Please enter the product category:");
        String category = scanner.next();
        System.out.println("Please enter the product description:");
        String description = scanner.next();
        Product product = new Product();


        product.setName(name);
        product.setPrice(price);
        product.setQuantity(quantity);
        product.setCategory(category);
        product.setDescription(description);
        System.out.println(product);


        Product created = productController.createProduct(product);
        System.out.println("Product Details " + created);
    }
}
