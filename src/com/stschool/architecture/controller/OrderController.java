package com.stschool.architecture.controller;

import com.stschool.architecture.model.Order;
import com.stschool.architecture.service.OrderService;

public class OrderController {
    public  Order  Placeorder(Order order) {
        System.out.println("OrderController Called ");
        System.out.println("Order ID : " + order.getOrderId());
        System.out.println("Customer Name : " + order.getCustomerName());
        System.out.println("Price of the Order : "  + order.getPrice());
        System.out.println("Quantity of the Order : " + order.getQuantity());
        System.out.println("Name of the Product : " + order.getProduct());
        OrderService orderService = new OrderService();
        System.out.println(order);

       return  orderService.placeorder(order);
    }
}
