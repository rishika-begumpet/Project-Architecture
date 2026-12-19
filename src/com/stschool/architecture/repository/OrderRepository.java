package com.stschool.architecture.repository;

import com.stschool.architecture.model.Order;

public class OrderRepository {
    int index = 0  ;

    Order[] orders = new Order[5];

    public Order placed(Order order) {
        orders[index] = order ;
        index++;
        System.out.println("Order Placed Successfully");
        return order;
    }
}
