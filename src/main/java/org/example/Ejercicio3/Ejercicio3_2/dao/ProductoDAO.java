package org.example.Ejercicio3.Ejercicio3_2.dao;

import org.example.Ejercicio3.Ejercicio3_2.models.Producto;

import java.util.List;
import java.util.Optional;

public interface ProductoDAO {
    Producto save(Producto p);
    Optional<Producto> findById(int id);
    List<Producto> findAll();
    boolean update(Producto p);
    boolean delete(int id);
}