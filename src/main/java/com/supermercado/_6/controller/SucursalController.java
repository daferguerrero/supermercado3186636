package com.supermercado._6.controller;

import com.supermercado._6.entity.SucursalEntity;
import com.supermercado._6.service.SucursalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.awt.*;
import java.util.Optional;
import java.util.List;

@Controller
@RestController
@RequestMapping(path = "/sucursales")
public class SucursalController {
    @Autowired
    private SucursalService sucursalService;

    //CREATE - Crear una sucursal
    @PostMapping("/crear")
    public SucursalEntity crearSucursal(@RequestBody SucursalEntity sucursalEntity) {
        sucursalService.crearSucursal(sucursalEntity);
        return sucursalEntity;
    }

    //READ - Listar todas las sucursales
    @GetMapping
    public List<SucursalEntity> listarSucursales() {
      return sucursalService.listarSucursales();
    }

    //Listar una sucursal por id
    @GetMapping("/{id}")
    public Optional<SucursalEntity> listarSucursal(@PathVariable("id") Long id) {
        return sucursalService.listarSucursal(id);
    }

    //UPDATE - Editar sucursal id
    @PutMapping("/editar/{id}")
    public SucursalEntity editarSucursal(@RequestBody SucursalEntity sucursalEntity, @PathVariable Long id) {
        sucursalService.editarSucursal(id, sucursalEntity);
        return sucursalEntity;
    }

    //DELETE - Borrar sucursal id
    @DeleteMapping("eliminar/{id}")
    public void eliminarSucursal(@PathVariable("id") Long id) {
        sucursalService.eliminarSucursal(id);
    }
}
