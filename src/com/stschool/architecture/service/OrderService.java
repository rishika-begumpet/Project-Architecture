package com.stschool.architecture.service;

import com.stschool.architecture.model.Order;
import com.stschool.architecture.repository.OrderRepository;

public class OrderService {
    public Order placeorder(Order order){
        order.setDelivered(true);
        order.setOrderDate("221209");
        order.setOrderType("Online");
        OrderRepository orderRepository = new OrderRepository();
        orderRepository.placed(order);
        return order;

    }
}
