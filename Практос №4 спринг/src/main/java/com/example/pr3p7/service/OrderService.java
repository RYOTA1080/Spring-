package com.example.pr3p7.service;

import com.example.pr3p7.model.OrderModel;

import java.util.List;
import java.util.Optional;

public interface OrderService {

    List<OrderModel> findAll();

    Optional<OrderModel> findById(Integer id);

    List<OrderModel> search(String field, String value);

    OrderModel save(OrderModel order);

    void delete(Integer id);
}
