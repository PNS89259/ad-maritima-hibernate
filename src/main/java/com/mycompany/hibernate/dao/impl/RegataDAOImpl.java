package com.mycompany.hibernate.dao.impl;

import com.mycompany.hibernate.dao.RegataDAO;
import com.mycompany.hibernate.modelo.Regata;
import com.mycompany.hibernate.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

public class RegataDAOImpl implements RegataDAO {

    private static final Logger log = LoggerFactory.getLogger(RegataDAOImpl.class);

    @Override
    public Regata findById(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.find(Regata.class, id);
        }
    }

    @Override
    public List<Regata> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Regata", Regata.class)
                    .getResultList();
        }
    }

    @Override
    public Regata save(Regata regata) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            try {
                session.persist(regata);
                tx.commit();
                return regata;
            } catch (RuntimeException excepcion) {
                if (tx.isActive()) {
                    tx.rollback();
                }
                log.error("Error guardando Regata: {}", regata, excepcion);
                throw excepcion;
            }
        }
    }

    @Override
    public Regata update(Regata regata) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            try {
                Regata gestionado = session.merge(regata);
                tx.commit();
                return gestionado;
            } catch (RuntimeException excepcion) {
                if (tx.isActive()) {
                    tx.rollback();
                }
                log.error("Error actualizando Regata id={}", regata.getId(), excepcion);
                throw excepcion;
            }
        }
    }

    @Override
    public void delete(Regata regata) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            try {
                session.remove(session.merge(regata));
                tx.commit();
            } catch (RuntimeException excepcion) {
                if (tx.isActive()) {
                    tx.rollback();
                }
                log.error("Error borrando Regata id={}", regata.getId(), excepcion);
                throw excepcion;
            }
        }
    }
}