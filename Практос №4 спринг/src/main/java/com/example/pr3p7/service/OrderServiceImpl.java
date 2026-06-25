package com.example.pr3p7.service;

import com.example.pr3p7.model.OrderModel;
import com.example.pr3p7.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;

    public OrderServiceImpl(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Override
    public List<OrderModel> findAll() {
        return orderRepository.findAll();
    }

    @Override
    public Optional<OrderModel> findById(Integer id) {
        return orderRepository.findById(id);
    }

    @Override
    public List<OrderModel> search(String field, String value) {
        if (field == null || value == null || value.isBlank()) {
            return orderRepository.findAll();
        }
        String v = value.trim();
        switch (field) {
            case "id":
                try {
                    return orderRepository.findById(Integer.valueOf(v)).map(List::of).orElse(List.of());
                } catch (NumberFormatException e) {
                    return List.of();
                }
            case "customersId":
                try {
                    return orderRepository.findByCustomersId(Integer.valueOf(v));
                } catch (NumberFormatException e) {
                    return List.of();
                }
            case "status":
                return orderRepository.findByStatusContainingIgnoreCase(v);
            default:
                return orderRepository.findAll();
        }
    }

    @Override
    public OrderModel save(OrderModel order) {
        return orderRepository.save(order);
    }

    @Override
    public void delete(Integer id) {
        orderRepository.deleteById(id);
    }
}
