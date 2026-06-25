package com.example.pr3p7.service;

import com.example.pr3p7.model.RolesModel;

import java.util.List;
import java.util.Optional;

public interface RolesService {

    List<RolesModel> findAll();

    Optional<RolesModel> findById(Integer id);

    List<RolesModel> search(String field, String value);

    RolesModel save(RolesModel roles);

    void delete(Integer id);
}
