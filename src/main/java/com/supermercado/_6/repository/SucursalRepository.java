package com.supermercado._6.repository;

import com.supermercado._6.entity.SucursalEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SucursalRepository extends JpaRepository <SucursalEntity, Long> {
}


/*
Metodos JPA:
CRUD
- save() - guardar
- findAll() - listar
- findById() - buscar por ID
- deleteById() - eliminar

 */