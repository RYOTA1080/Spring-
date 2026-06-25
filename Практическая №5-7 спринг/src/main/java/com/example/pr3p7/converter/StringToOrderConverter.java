package com.example.pr3p7.converter;

import com.example.pr3p7.model.OrderModel;
import com.example.pr3p7.service.OrderService;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

@Component
public class StringToOrderConverter implements Converter<String, OrderModel> {

    private final OrderService orderService;

    public StringToOrderConverter(OrderService orderService) {
        this.orderService = orderService;
    }

    @Override
    public OrderModel convert(String source) {
        if (source == null || source.isBlank()) {
            return null;
        }
        try {
            return orderService.findById(Integer.valueOf(source)).orElse(null);
        } catch (NumberFormatException e) {
            return null;
        }
    }
}
