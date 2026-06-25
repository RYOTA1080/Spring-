package com.example.pr3p7.service;

import com.example.pr3p7.model.CustomerModel;

import java.util.List;
import java.util.Optional;

public interface CustomerService {

    List<CustomerModel> findAll();

    Optional<CustomerModel> findById(Integer id);

    List<CustomerModel> search(String field, String value);

    CustomerModel save(CustomerModel customer);

    void delete(Integer id);
}
