package com.va.week10.repository;


import org.springframework.data.mongodb.repository.MongoRepository;

import com.va.week10.entity.Order;

public interface OrderRepository extends MongoRepository<Order, String> {
}
