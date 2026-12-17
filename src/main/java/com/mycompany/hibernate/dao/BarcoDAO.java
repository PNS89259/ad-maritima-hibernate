package com.mycompany.hibernate.dao;

import com.mycompany.hibernate.modelo.Barco;
import java.util.List;

public interface BarcoDAO extends GenericDAO<Barco> {

    // Buscar un barco por su ID
    Barco findById(Long id);

    // Obtener todos los barcos
    List<Barco> findAll();

    // Guardar un barco nuevo
    Barco save(Barco barco);

    // Actualizar un barco existente
    Barco update(Barco barco);

    // Eliminar un barco
    void delete(Barco barco);
}