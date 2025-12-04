package com.va.week10.service;



import java.util.List;

import com.va.week10.entity.Order;

public interface OrderService {
    Order placeOrder(Order orderRequest);
    List<Order> getAllOrders();
}
