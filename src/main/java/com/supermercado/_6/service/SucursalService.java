package com.supermercado._6.service;

import com.supermercado._6.entity.SucursalEntity;
import com.supermercado._6.repository.SucursalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SucursalService {
    @Autowired
    private SucursalRepository sucursalRepository;

    //CRUD
    //CREATE - Crear una nueva sucursal
    public void crearSucursal(SucursalEntity sucursalEntity) {
        sucursalRepository.save(sucursalEntity);
    }

    //READ - Listar todas las sucursales
    public List<SucursalEntity> listarSucursales() {
        return sucursalRepository.findAll();
    }

    //Listar una sucursal por id
    public Optional<SucursalEntity> listarSucursal(Long id) {
        return sucursalRepository.findById(id);
    }

    //UPDATE - Editar sucursal id
    public void editarSucursal(Long id, SucursalEntity sucursalEntity) {
        sucursalRepository.save(sucursalEntity);
    }

    //DELETE - Borrar sucursal id
    public boolean eliminarSucursal(Long Id) {
        if (sucursalRepository.existsById(Id)) {
            sucursalRepository.deleteById(Id);
            return true;
        }
        return false;
    }
}
