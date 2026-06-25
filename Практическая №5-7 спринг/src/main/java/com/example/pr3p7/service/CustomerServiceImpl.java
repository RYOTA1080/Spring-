package com.example.pr3p7.service;

import com.example.pr3p7.model.CustomerModel;
import com.example.pr3p7.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerServiceImpl(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    public List<CustomerModel> findAll() {
        return customerRepository.findAll();
    }

    @Override
    public Optional<CustomerModel> findById(Integer id) {
        return customerRepository.findById(id);
    }

    @Override
    public List<CustomerModel> search(String field, String value) {
        if (field == null || value == null || value.isBlank()) {
            return customerRepository.findAll();
        }
        String v = value.trim();
        switch (field) {
            case "id":
                try {
                    return customerRepository.findById(Integer.valueOf(v)).map(List::of).orElse(List.of());
                } catch (NumberFormatException e) {
                    return List.of();
                }
            case "name":
                return customerRepository.findByNameContainingIgnoreCase(v);
            case "rolesId":
                try {
                    return customerRepository.findByRolesId(Integer.valueOf(v));
                } catch (NumberFormatException e) {
                    return List.of();
                }
            case "address":
                return customerRepository.findByAddressContainingIgnoreCase(v);
            case "phone":
                return customerRepository.findByPhoneContainingIgnoreCase(v);
            default:
                return customerRepository.findAll();
        }
    }

    @Override
    public CustomerModel save(CustomerModel customer) {
        return customerRepository.save(customer);
    }

    @Override
    public void delete(Integer id) {
        customerRepository.deleteById(id);
    }
}
