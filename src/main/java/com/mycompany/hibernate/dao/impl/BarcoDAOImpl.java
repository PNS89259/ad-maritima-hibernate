package com.mycompany.hibernate.dao.impl;

import com.mycompany.hibernate.dao.BarcoDAO;
import com.mycompany.hibernate.modelo.Barco;
import com.mycompany.hibernate.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

public class BarcoDAOImpl implements BarcoDAO {

    private static final Logger log = LoggerFactory.getLogger(BarcoDAOImpl.class);

    // ════════════════════════════════════════
    // READ: operaciones de lectura (no necesitan transacción)
    // ════════════════════════════════════════

    @Override
    public Barco findById(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.find(Barco.class, id);
        }
    }

    @Override
    public List<Barco> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Barco", Barco.class).getResultList();
        }
    }

    // ════════════════════════════════════════
    // WRITE: necesitan transacción + manejo de errores
    // ════════════════════════════════════════

    @Override
    public Barco save(Barco barco) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            try {
                session.persist(barco);          // ← API moderna JPA
                tx.commit();
                return barco;
            } catch (RuntimeException excepcion) {
                if (tx.isActive()) {
                    tx.rollback();               // ← deshacer si algo falla
                }
                log.error("Error guardando Barco: {}", barco, excepcion);
                throw excepcion;                 // ← relanzamos: la capa superior decide
            }
        }
    }

    @Override
    public Barco update(Barco barco) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            try {
                Barco gestionado = session.merge(barco);   // ← merge devuelve copia gestionada
                tx.commit();
                return gestionado;
            } catch (RuntimeException excepcion) {
                if (tx.isActive()) {
                    tx.rollback();
                }
                log.error("Error actualizando Barco con id={}: {}", barco.getId(), barco, excepcion);
                throw excepcion;
            }
        }
    }

    @Override
    public void delete(Barco barco) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            try {
                // re-atachamos primero para evitar errores con entidades detached
                Barco gestionado = session.merge(barco);
                session.remove(gestionado);                // ← API moderna JPA
                tx.commit();
            } catch (RuntimeException excepcion) {
                if (tx.isActive()) {
                    tx.rollback();
                }
                log.error("Error borrando Barco con id={}", barco.getId(), excepcion);
                throw excepcion;
            }
        }
    }
}