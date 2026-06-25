package com.example.pr3p7.service;

import com.example.pr3p7.model.InventoryModel;

import java.util.List;
import java.util.Optional;

public interface InventoryService {

    List<InventoryModel> findAll();

    Optional<InventoryModel> findById(Integer id);

    List<InventoryModel> search(String field, String value);

    InventoryModel save(InventoryModel inventory);

    void delete(Integer id);
}
