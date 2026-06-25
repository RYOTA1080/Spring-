package com.example.pr3p7.service;

import com.example.pr3p7.model.WarehouseModel;
import com.example.pr3p7.repository.WarehouseRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class WarehouseServiceImpl implements WarehouseService {

    private final WarehouseRepository warehouseRepository;

    public WarehouseServiceImpl(WarehouseRepository warehouseRepository) {
        this.warehouseRepository = warehouseRepository;
    }

    @Override
    public List<WarehouseModel> findAll() {
        return warehouseRepository.findAll();
    }

    @Override
    public Optional<WarehouseModel> findById(Integer id) {
        return warehouseRepository.findById(id);
    }

    @Override
    public List<WarehouseModel> search(String field, String value) {
        if (field == null || value == null || value.isBlank()) {
            return warehouseRepository.findAll();
        }
        String v = value.trim();
        switch (field) {
            case "id":
                try {
                    return warehouseRepository.findById(Integer.valueOf(v)).map(List::of).orElse(List.of());
                } catch (NumberFormatException e) {
                    return List.of();
                }
            case "name":
                return warehouseRepository.findByNameContainingIgnoreCase(v);
            case "address":
                return warehouseRepository.findByAddressContainingIgnoreCase(v);
            default:
                return warehouseRepository.findAll();
        }
    }

    @Override
    public WarehouseModel save(WarehouseModel warehouse) {
        return warehouseRepository.save(warehouse);
    }

    @Override
    public void delete(Integer id) {
        warehouseRepository.deleteById(id);
    }
}
