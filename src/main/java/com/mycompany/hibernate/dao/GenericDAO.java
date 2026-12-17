package com.mycompany.hibernate.dao;

import java.util.List;

/**
 * Interfaz DAO genérica. La T representa cualquier tipo de entidad.
 */
public interface GenericDAO<T> {
    T findById(Long id);
    List<T> findAll();
    T save(T entity);
    T update(T entity);
    void delete(T entity);
}