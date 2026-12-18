package com.stschool.architecture.model;

public class Product {
   public String name;
   public String description;
   public double price;
   public int quantity;
   public String category;
   public Product(String name, String description, double price, int quantity, String category) {
       this.name = name;
       this.description = description;
       this.price = price;
       this.quantity = quantity;
       this.category = category;
   }
}
