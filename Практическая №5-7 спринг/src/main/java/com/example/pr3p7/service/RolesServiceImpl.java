package com.example.pr3p7.service;

import com.example.pr3p7.model.RolesModel;
import com.example.pr3p7.repository.RolesRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RolesServiceImpl implements RolesService {

    private final RolesRepository rolesRepository;

    public RolesServiceImpl(RolesRepository rolesRepository) {
        this.rolesRepository = rolesRepository;
    }

    @Override
    public List<RolesModel> findAll() {
        return rolesRepository.findAll();
    }

    @Override
    public Optional<RolesModel> findById(Integer id) {
        return rolesRepository.findById(id);
    }

    @Override
    public List<RolesModel> search(String field, String value) {
        if (field == null || value == null || value.isBlank()) {
            return rolesRepository.findAll();
        }
        String v = value.trim();
        switch (field) {
            case "id":
                try {
                    return rolesRepository.findById(Integer.valueOf(v)).map(List::of).orElse(List.of());
                } catch (NumberFormatException e) {
                    return List.of();
                }
            case "role":
                return rolesRepository.findByRoleContainingIgnoreCase(v);
            default:
                return rolesRepository.findAll();
        }
    }

    @Override
    public RolesModel save(RolesModel roles) {
        return rolesRepository.save(roles);
    }

    @Override
    public void delete(Integer id) {
        rolesRepository.deleteById(id);
    }
}
