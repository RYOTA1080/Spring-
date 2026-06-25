package com.example.pr3p7.service;

import com.example.pr3p7.model.WarehouseModel;

import java.util.List;
import java.util.Optional;

public interface WarehouseService {

    List<WarehouseModel> findAll();

    Optional<WarehouseModel> findById(Integer id);

    List<WarehouseModel> search(String field, String value);

    WarehouseModel save(WarehouseModel warehouse);

    void delete(Integer id);
}
