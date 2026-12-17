package com.mycompany.hibernate.dao.impl;

import com.mycompany.hibernate.dao.MantenimientoDAO;
import com.mycompany.hibernate.modelo.Mantenimiento;
import com.mycompany.hibernate.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

public class MantenimientoDAOImpl implements MantenimientoDAO {

    private static final Logger log = LoggerFactory.getLogger(MantenimientoDAOImpl.class);

    @Override
    public Mantenimiento findById(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.find(Mantenimiento.class, id);
        }
    }

    @Override
    public List<Mantenimiento> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Mantenimiento", Mantenimiento.class)
                    .getResultList();
        }
    }

    @Override
    public Mantenimiento save(Mantenimiento mantenimiento) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            try {
                session.persist(mantenimiento);
                tx.commit();
                return mantenimiento;
            } catch (RuntimeException excepcion) {
                if (tx.isActive()) {
                    tx.rollback();
                }
                log.error("Error guardando Mantenimiento: {}", mantenimiento, excepcion);
                throw excepcion;
            }
        }
    }

    @Override
    public Mantenimiento update(Mantenimiento mantenimiento) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            try {
                Mantenimiento gestionado = session.merge(mantenimiento);
                tx.commit();
                return gestionado;
            } catch (RuntimeException excepcion) {
                if (tx.isActive()) {
                    tx.rollback();
                }
                log.error("Error actualizando Mantenimiento id={}", mantenimiento.getId(), excepcion);
                throw excepcion;
            }
        }
    }

    @Override
    public void delete(Mantenimiento mantenimiento) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            try {
                session.remove(session.merge(mantenimiento));
                tx.commit();
            } catch (RuntimeException excepcion) {
                if (tx.isActive()) {
                    tx.rollback();
                }
                log.error("Error borrando Mantenimiento id={}", mantenimiento.getId(), excepcion);
                throw excepcion;
            }
        }
    }
}