package com.example.pr3p7.repository;

import com.example.pr3p7.model.RolesModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RolesRepository extends JpaRepository<RolesModel, Integer> {

    List<RolesModel> findByRoleContainingIgnoreCase(String value);
}
