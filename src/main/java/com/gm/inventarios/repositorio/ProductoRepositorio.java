package com.gm.inventarios.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gm.inventarios.modelo.Producto;

public interface ProductoRepositorio extends JpaRepository<Producto, Integer> {
}
