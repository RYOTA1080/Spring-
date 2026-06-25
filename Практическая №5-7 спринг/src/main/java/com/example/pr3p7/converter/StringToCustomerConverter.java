package com.example.pr3p7.converter;

import com.example.pr3p7.model.CustomerModel;
import com.example.pr3p7.service.CustomerService;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

@Component
public class StringToCustomerConverter implements Converter<String, CustomerModel> {

    private final CustomerService customerService;

    public StringToCustomerConverter(CustomerService customerService) {
        this.customerService = customerService;
    }

    @Override
    public CustomerModel convert(String source) {
        if (source == null || source.isBlank()) {
            return null;
        }
        try {
            return customerService.findById(Integer.valueOf(source)).orElse(null);
        } catch (NumberFormatException e) {
            return null;
        }
    }
}
