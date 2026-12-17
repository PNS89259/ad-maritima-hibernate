package com.mycompany.hibernate.dao;
import com.mycompany.hibernate.modelo.Amarre;

import java.util.List;

public interface AmarreDAO extends GenericDAO<Amarre> {
    Amarre findById(Long id);
    List<Amarre> findAll();
    Amarre save(Amarre amarre);
    Amarre update(Amarre amarre);
    void delete(Amarre amarre);
}
