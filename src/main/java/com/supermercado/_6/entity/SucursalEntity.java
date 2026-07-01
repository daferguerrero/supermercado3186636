package com.supermercado._6.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity

@Table(name = "sucursal")
public class SucursalEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_sucursal", unique = true, nullable = false)
    private Long id_sucursal;

    @Column(name ="nombre_sucursal", nullable = false)
    private String nombre_sucursal;

    @Column(name = "direccion_sucursal")
    private String direccion_sucursal;
}
