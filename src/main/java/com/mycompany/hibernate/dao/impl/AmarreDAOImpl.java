package com.mycompany.hibernate.dao.impl;

import com.mycompany.hibernate.dao.AmarreDAO;
import com.mycompany.hibernate.modelo.Amarre;
import com.mycompany.hibernate.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

public class AmarreDAOImpl implements AmarreDAO {

    private static final Logger log = LoggerFactory.getLogger(AmarreDAOImpl.class);

    @Override
    public Amarre findById(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.find(Amarre.class, id);
        }
    }

    @Override
    public List<Amarre> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Amarre", Amarre.class)
                    .getResultList();
        }
    }

    @Override
    public Amarre save(Amarre amarre) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            try {
                session.persist(amarre);
                tx.commit();
                return amarre;
            } catch (RuntimeException excepcion) {
                if (tx.isActive()) {
                    tx.rollback();
                }
                log.error("Error guardando Amarre: {}", amarre, excepcion);
                throw excepcion;
            }
        }
    }

    @Override
    public Amarre update(Amarre amarre) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            try {
                Amarre gestionado = session.merge(amarre);
                tx.commit();
                return gestionado;
            } catch (RuntimeException excepcion) {
                if (tx.isActive()) {
                    tx.rollback();
                }
                log.error("Error actualizando Amarre id={}", amarre.getId(), excepcion);
                throw excepcion;
            }
        }
    }

    @Override
    public void delete(Amarre amarre) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            try {
                session.remove(session.merge(amarre));
                tx.commit();
            } catch (RuntimeException excepcion) {
                if (tx.isActive()) {
                    tx.rollback();
                }
                log.error("Error borrando Amarre id={}", amarre.getId(), excepcion);
                throw excepcion;
            }
        }
    }
}