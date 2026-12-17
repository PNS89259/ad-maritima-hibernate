package com.mycompany.hibernate.dao;
import com.mycompany.hibernate.modelo.Mantenimiento;

import java.util.List;

public interface MantenimientoDAO extends GenericDAO<Mantenimiento> {
    Mantenimiento findById(Long id);
    List<Mantenimiento> findAll();
    Mantenimiento save(Mantenimiento mantenimiento);
    Mantenimiento update(Mantenimiento mantenimiento);
    void delete(Mantenimiento mantenimiento);
}