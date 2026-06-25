package com.example.pr3p7.service;

import com.example.pr3p7.model.InventoryModel;
import com.example.pr3p7.repository.InventoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class InventoryServiceImpl implements InventoryService {

    private final InventoryRepository inventoryRepository;

    public InventoryServiceImpl(InventoryRepository inventoryRepository) {
        this.inventoryRepository = inventoryRepository;
    }

    @Override
    public List<InventoryModel> findAll() {
        return inventoryRepository.findAll();
    }

    @Override
    public Optional<InventoryModel> findById(Integer id) {
        return inventoryRepository.findById(id);
    }

    @Override
    public List<InventoryModel> search(String field, String value) {
        if (field == null || value == null || value.isBlank()) {
            return inventoryRepository.findAll();
        }
        String v = value.trim();
        switch (field) {
            case "id":
                try {
                    return inventoryRepository.findById(Integer.valueOf(v)).map(List::of).orElse(List.of());
                } catch (NumberFormatException e) {
                    return List.of();
                }
            case "productId":
                try {
                    return inventoryRepository.findByProductId(Integer.valueOf(v));
                } catch (NumberFormatException e) {
                    return List.of();
                }
            case "warehouseId":
                try {
                    return inventoryRepository.findByWarehouseId(Integer.valueOf(v));
                } catch (NumberFormatException e) {
                    return List.of();
                }
            case "quantityOnWarehouse":
                try {
                    return inventoryRepository.findByQuantityOnWarehouse(Integer.valueOf(v));
                } catch (NumberFormatException e) {
                    return List.of();
                }
            default:
                return inventoryRepository.findAll();
        }
    }

    @Override
    public InventoryModel save(InventoryModel inventory) {
        return inventoryRepository.save(inventory);
    }

    @Override
    public void delete(Integer id) {
        inventoryRepository.deleteById(id);
    }
}
