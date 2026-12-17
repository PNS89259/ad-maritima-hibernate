package com.mycompany.hibernate.dao;

import com.mycompany.hibernate.modelo.Regata;

import java.util.List;

public interface RegataDAO extends GenericDAO<Regata> {
    Regata findById(Long id);
    List<Regata> findAll();
    Regata save(Regata regata);
    Regata update(Regata regata);
    void delete(Regata regata);
}