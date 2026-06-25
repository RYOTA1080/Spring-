package com.example.pr3p7.repository;

import com.example.pr3p7.model.OrderModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<OrderModel, Integer> {

    List<OrderModel> findByCustomer_NameContainingIgnoreCase(String value);

    List<OrderModel> findByStatusContainingIgnoreCase(String value);
}
