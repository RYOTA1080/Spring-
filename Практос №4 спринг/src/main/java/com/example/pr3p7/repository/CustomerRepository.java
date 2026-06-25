package com.example.pr3p7.repository;

import com.example.pr3p7.model.CustomerModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CustomerRepository extends JpaRepository<CustomerModel, Integer> {

    List<CustomerModel> findByNameContainingIgnoreCase(String name);

    List<CustomerModel> findByRolesId(Integer rolesId);

    List<CustomerModel> findByAddressContainingIgnoreCase(String address);

    List<CustomerModel> findByPhoneContainingIgnoreCase(String phone);
}
