package com.stschool.architecture.ui;

import com.stschool.architecture.controller.OrderController;
import com.stschool.architecture.model.Order;
import com.stschool.architecture.model.Product;
import com.stschool.architecture.util.ScannerUtil;

import java.util.Scanner;

public class OrderUI {
    public void orderr() {
        Scanner scanner = ScannerUtil.getScanner();
        System.out.println("Place the Order ");
        System.out.println("Enter the ID  : ");
         int id = scanner.nextInt();
         System.out.println("Enter the Customer Name : ");
         String customerName = scanner.next();
         System.out.println("Enter the Product Name : ");
         String productName = scanner.next();
         System.out.println("Enter the Quantity : ");
         int quantity = scanner.nextInt();
         System.out.println("Enter the Price : ");
         double price = scanner.nextDouble();
        ScannerUtil.closed();
        Order order = new Order();
        order.setOrderId(id);
        order.setCustomerName(customerName);
        order.setQuantity(quantity);
        order.setPrice(price);
        order.setProduct(productName);
        OrderController orderController = new OrderController();
          Order ordered  =  orderController.Placeorder(order);
          System.out.println( "Order Details : " + ordered);
    }
}
